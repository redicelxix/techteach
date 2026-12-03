package com.techteach.portal.payment;

import org.junit.jupiter.api.Test;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RazorpayGatewayTest {
    @Test
    void verifiesCheckoutAndWebhookHmacSignatures() throws Exception {
        RazorpayGateway gateway = new RazorpayGateway("rzp_test_key", "checkout-secret", "webhook-secret");
        String checkoutMessage = "order_test_123|pay_test_456";
        String webhookBody = "{\"event\":\"payment.captured\"}";

        assertTrue(gateway.verifyCheckoutSignature("order_test_123", "pay_test_456",
                hmac("checkout-secret", checkoutMessage)));
        assertTrue(gateway.verifyWebhookSignature(webhookBody, hmac("webhook-secret", webhookBody)));
        assertFalse(gateway.verifyCheckoutSignature("order_test_123", "pay_test_456", "not-a-signature"));
    }

    private String hmac(String secret, String message) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        return HexFormat.of().formatHex(mac.doFinal(message.getBytes(StandardCharsets.UTF_8)));
    }
}
