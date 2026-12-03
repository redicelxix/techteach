package com.techteach.portal.payment;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techteach.portal.account.AccountRole;
import com.techteach.portal.account.AccountStatus;
import com.techteach.portal.account.UserAccount;
import com.techteach.portal.cart.CartItemRepository;
import com.techteach.portal.learning.EnrollmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static com.techteach.portal.payment.PaymentDtos.VerifyRequest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PaymentServiceTest {
    private static final String ORDER_ID = "order_test_123";
    private static final String PAYMENT_ID = "pay_test_456";

    private PaymentOrderRepository payments;
    private RazorpayGateway gateway;
    private PaymentFulfillmentService fulfillment;
    private PaymentService paymentService;
    private UserAccount student;
    private PaymentOrder order;

    @BeforeEach
    void setUp() {
        CartItemRepository cartItems = mock(CartItemRepository.class);
        EnrollmentRepository enrollments = mock(EnrollmentRepository.class);
        payments = mock(PaymentOrderRepository.class);
        gateway = mock(RazorpayGateway.class);
        fulfillment = mock(PaymentFulfillmentService.class);
        paymentService = new PaymentService(cartItems, enrollments, payments, gateway, fulfillment, new ObjectMapper());
        student = new UserAccount("Learner", "learner@example.com", "hash",
                AccountRole.STUDENT, AccountStatus.ACTIVE);
        order = new PaymentOrder(student, ORDER_ID, 2500, "INR");
        when(payments.findByRazorpayOrderIdAndUserId(ORDER_ID, null)).thenReturn(Optional.of(order));
    }

    @Test
    void verifiesCapturedPaymentAndFulfillsOrder() {
        when(gateway.verifyCheckoutSignature(ORDER_ID, PAYMENT_ID, "valid-signature")).thenReturn(true);
        when(gateway.fetchPayment(PAYMENT_ID))
                .thenReturn(new RazorpayGateway.GatewayPayment(PAYMENT_ID, ORDER_ID, 2500, "INR", "captured"));

        PaymentDtos.VerificationResponse response = paymentService.verify(
                student, new VerifyRequest(ORDER_ID, PAYMENT_ID, "valid-signature"));

        assertTrue(response.paid());
        verify(fulfillment).markSuccessful(ORDER_ID, PAYMENT_ID, 2500, "INR");
    }

    @Test
    void rejectsUncapturedPaymentWithoutFulfillingOrder() {
        when(gateway.verifyCheckoutSignature(ORDER_ID, PAYMENT_ID, "valid-signature")).thenReturn(true);
        when(gateway.fetchPayment(PAYMENT_ID))
                .thenReturn(new RazorpayGateway.GatewayPayment(PAYMENT_ID, ORDER_ID, 2500, "INR", "created"));

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> paymentService.verify(student, new VerifyRequest(ORDER_ID, PAYMENT_ID, "valid-signature")));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verify(fulfillment, never()).markSuccessful(ORDER_ID, PAYMENT_ID, 2500, "INR");
    }

    @Test
    void rejectsDifferentPaymentIdForAlreadySuccessfulOrder() {
        order.markSuccessful(PAYMENT_ID);
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> paymentService.verify(student, new VerifyRequest(ORDER_ID, "pay_other", "unused")));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verify(gateway, never()).fetchPayment("pay_other");
    }
}
