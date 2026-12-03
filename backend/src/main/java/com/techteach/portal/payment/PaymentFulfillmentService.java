package com.techteach.portal.payment;

import com.techteach.portal.cart.CartItemRepository;
import com.techteach.portal.learning.Enrollment;
import com.techteach.portal.learning.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PaymentFulfillmentService {
    private final PaymentOrderRepository payments;
    private final EnrollmentRepository enrollments;
    private final CartItemRepository cartItems;

    public PaymentFulfillmentService(PaymentOrderRepository payments, EnrollmentRepository enrollments,
                                     CartItemRepository cartItems) {
        this.payments = payments;
        this.enrollments = enrollments;
        this.cartItems = cartItems;
    }

    @Transactional
    public boolean markSuccessful(String razorpayOrderId, String paymentId, long amountPaise, String currency) {
        PaymentOrder order = payments.findByRazorpayOrderIdForUpdate(razorpayOrderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment order was not found."));
        if (order.getStatus() == PaymentStatus.SUCCESS) {
            if (!paymentId.equals(order.getRazorpayPaymentId())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "This order is already linked to another payment.");
            }
            return false;
        }
        if (order.getStatus() != PaymentStatus.PENDING
                || order.getAmountPaise() != amountPaise
                || !order.getCurrency().equals(currency)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Payment details do not match the pending order.");
        }

        order.markSuccessful(paymentId);
        List<String> courseIds = order.getItems().stream()
                .map(item -> item.getCourse().getId())
                .toList();
        order.getItems().forEach(item -> {
            String courseId = item.getCourse().getId();
            if (!enrollments.existsByUserIdAndCourseId(order.getUser().getId(), courseId)) {
                enrollments.save(new Enrollment(order.getUser(), item.getCourse(), order));
            }
        });
        cartItems.deleteAllByUserIdAndCourseIdIn(order.getUser().getId(), courseIds);
        return true;
    }

    @Transactional
    public void markFailed(String razorpayOrderId) {
        payments.findByRazorpayOrderIdForUpdate(razorpayOrderId)
                .ifPresent(PaymentOrder::markFailed);
    }
}
