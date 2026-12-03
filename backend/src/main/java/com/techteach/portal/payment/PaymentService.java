package com.techteach.portal.payment;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.techteach.portal.account.AccountRole;
import com.techteach.portal.account.UserAccount;
import com.techteach.portal.cart.CartItem;
import com.techteach.portal.cart.CartItemRepository;
import com.techteach.portal.course.Course;
import com.techteach.portal.learning.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static com.techteach.portal.payment.PaymentDtos.*;

@Service
public class PaymentService {
    private final CartItemRepository cartItems;
    private final EnrollmentRepository enrollments;
    private final PaymentOrderRepository payments;
    private final RazorpayGateway gateway;
    private final PaymentFulfillmentService fulfillment;
    private final ObjectMapper objectMapper;

    public PaymentService(CartItemRepository cartItems, EnrollmentRepository enrollments,
                          PaymentOrderRepository payments, RazorpayGateway gateway,
                          PaymentFulfillmentService fulfillment, ObjectMapper objectMapper) {
        this.cartItems = cartItems;
        this.enrollments = enrollments;
        this.payments = payments;
        this.gateway = gateway;
        this.fulfillment = fulfillment;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public CheckoutOrder createOrder(UserAccount user) {
        requireStudent(user);
        List<CartItem> cart = cartItems.findAllByUserIdOrderByAddedAtAsc(user.getId());
        if (cart.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Add at least one course to your cart first.");
        }
        List<CartItem> freeCourses = cart.stream()
                .filter(item -> item.getCourse().getPricePaise() == 0)
                .toList();
        freeCourses.forEach(item -> {
            String courseId = item.getCourse().getId();
            if (!enrollments.existsByUserIdAndCourseId(user.getId(), courseId)) {
                enrollments.save(new com.techteach.portal.learning.Enrollment(user, item.getCourse(), null));
            }
        });
        if (!freeCourses.isEmpty()) {
            cartItems.deleteAllByUserIdAndCourseIdIn(user.getId(),
                    freeCourses.stream().map(item -> item.getCourse().getId()).toList());
        }
        List<CartItem> purchasable = cart.stream()
                .filter(item -> item.getCourse().getPricePaise() > 0)
                .filter(item -> !enrollments.existsByUserIdAndCourseId(user.getId(), item.getCourse().getId()))
                .toList();
        if (purchasable.isEmpty()) {
            if (!freeCourses.isEmpty()) {
                return new CheckoutOrder(null, null, 0, "INR", "TechTeach", "Free course enrollment", user.getEmail());
            }
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Every course in your cart is already in your library.");
        }
        long amount = purchasable.stream()
                .mapToLong(item -> item.getCourse().getPricePaise())
                .reduce(0L, Math::addExact);
        RazorpayGateway.GatewayOrder gatewayOrder = gateway.createOrder(amount);
        PaymentOrder order = new PaymentOrder(user, gatewayOrder.id(), gatewayOrder.amountPaise(), gatewayOrder.currency());
        purchasable.forEach(item -> order.addItem(new PaymentItem(item.getCourse(), item.getCourse().getPricePaise())));
        payments.save(order);
        String title = purchasable.size() == 1
                ? purchasable.get(0).getCourse().getTitle()
                : purchasable.size() + " TechTeach courses";
        return new CheckoutOrder(gateway.getKeyId(), gatewayOrder.id(), gatewayOrder.amountPaise(), "INR",
                "TechTeach", title, user.getEmail());
    }

    public VerificationResponse verify(UserAccount user, VerifyRequest request) {
        requireStudent(user);
        PaymentOrder order = payments.findByRazorpayOrderIdAndUserId(request.razorpayOrderId(), user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment order was not found."));
        if (order.getStatus() == PaymentStatus.SUCCESS) {
            if (!request.razorpayPaymentId().equals(order.getRazorpayPaymentId())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "This order is already confirmed with a different payment.");
            }
            return new VerificationResponse(true, "Payment was already confirmed.");
        }
        if (!gateway.verifyCheckoutSignature(request.razorpayOrderId(), request.razorpayPaymentId(),
                request.razorpaySignature())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Razorpay payment signature is invalid.");
        }

        RazorpayGateway.GatewayPayment payment = gateway.fetchPayment(request.razorpayPaymentId());
        if (!payment.orderId().equals(order.getRazorpayOrderId())
                || payment.amountPaise() != order.getAmountPaise()
                || !payment.currency().equals(order.getCurrency())
                || !"captured".equals(payment.status())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Razorpay has not confirmed a captured payment for this order yet.");
        }
        fulfillment.markSuccessful(order.getRazorpayOrderId(), payment.id(), payment.amountPaise(), payment.currency());
        return new VerificationResponse(true, "Payment verified. Your courses are now in your learning library.");
    }

    @Transactional
    public void handleWebhook(String rawBody) {
        JsonNode event;
        try {
            event = objectMapper.readTree(rawBody);
        } catch (JsonProcessingException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Webhook payload is not valid JSON.");
        }
        String type = event.path("event").asText();
        JsonNode entity = event.path("payload").path("payment").path("entity");
        if ("payment.captured".equals(type)) {
            fulfillment.markSuccessful(entity.path("order_id").asText(),
                    entity.path("id").asText(),
                    entity.path("amount").asLong(-1),
                    entity.path("currency").asText());
        } else if ("payment.failed".equals(type)) {
            fulfillment.markFailed(entity.path("order_id").asText());
        }
    }

    private void requireStudent(UserAccount user) {
        if (user.getRole() != AccountRole.STUDENT) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only student accounts can purchase courses.");
        }
    }
}
