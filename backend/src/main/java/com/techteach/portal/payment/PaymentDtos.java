package com.techteach.portal.payment;

import jakarta.validation.constraints.NotBlank;

public final class PaymentDtos {
    private PaymentDtos() {
    }

    public record VerifyRequest(
            @NotBlank String razorpayOrderId,
            @NotBlank String razorpayPaymentId,
            @NotBlank String razorpaySignature) {
    }

    public record CheckoutOrder(String keyId, String orderId, long amount, String currency, String name,
                                String description, String email) {
    }

    public record VerificationResponse(boolean paid, String message) {
    }
}
