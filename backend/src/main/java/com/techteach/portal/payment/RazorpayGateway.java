package com.techteach.portal.payment;

import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;
import java.util.UUID;

@Component
public class RazorpayGateway {
    private static final String API_URL = "https://api.razorpay.com/v1";
    private static final Logger logger = LoggerFactory.getLogger(RazorpayGateway.class);
    private final RestClient restClient = RestClient.create();
    private final String keyId;
    private final String keySecret;
    private final String webhookSecret;

    public RazorpayGateway(@Value("${app.razorpay.key-id:}") String keyId,
                           @Value("${app.razorpay.key-secret:}") String keySecret,
                           @Value("${app.razorpay.webhook-secret:}") String webhookSecret) {
        this.keyId = keyId;
        this.keySecret = keySecret;
        this.webhookSecret = webhookSecret;
    }

    public GatewayOrder createOrder(long amountPaise) {
        requireApiCredentials();
        JsonNode response;
        try {
            response = restClient.post()
                    .uri(API_URL + "/orders")
                    .headers(headers -> headers.setBasicAuth(keyId, keySecret))
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of(
                            "amount", amountPaise,
                            "currency", "INR",
                            "receipt", "tt-" + UUID.randomUUID().toString().replace("-", "").substring(0, 24)
                    ))
                    .retrieve()
                    .body(JsonNode.class);
        } catch (RestClientException exception) {
            logger.warn("Razorpay order creation failed.", exception);
            throw gatewayUnavailable();
        }
        if (response == null || !response.hasNonNull("id")
                || response.path("amount").asLong(-1) != amountPaise
                || !"INR".equals(response.path("currency").asText())) {
            throw gatewayUnavailable();
        }
        return new GatewayOrder(response.path("id").asText(), response.path("amount").asLong(),
                response.path("currency").asText());
    }

    public GatewayPayment fetchPayment(String paymentId) {
        requireApiCredentials();
        JsonNode response;
        try {
            response = restClient.get()
                    .uri(API_URL + "/payments/{paymentId}", paymentId)
                    .headers(headers -> headers.setBasicAuth(keyId, keySecret))
                    .retrieve()
                    .body(JsonNode.class);
        } catch (RestClientException exception) {
            logger.warn("Razorpay payment lookup failed.", exception);
            throw gatewayUnavailable();
        }
        if (response == null || !response.hasNonNull("id")) {
            throw gatewayUnavailable();
        }
        return new GatewayPayment(
                response.path("id").asText(),
                response.path("order_id").asText(),
                response.path("amount").asLong(-1),
                response.path("currency").asText(),
                response.path("status").asText()
        );
    }

    public boolean verifyCheckoutSignature(String orderId, String paymentId, String signature) {
        requireApiCredentials();
        return signatureMatches(keySecret, orderId + "|" + paymentId, signature);
    }

    public boolean verifyWebhookSignature(String rawBody, String signature) {
        if (webhookSecret.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Razorpay webhook verification is not configured. Set RAZORPAY_WEBHOOK_SECRET.");
        }
        return signatureMatches(webhookSecret, rawBody, signature);
    }

    public String getKeyId() {
        requireApiCredentials();
        return keyId;
    }

    private boolean signatureMatches(String secret, String message, String signature) {
        if (signature == null || signature.isBlank()) {
            return false;
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] expected = mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
            byte[] provided = HexFormat.of().parseHex(signature);
            return MessageDigest.isEqual(expected, provided);
        } catch (IllegalArgumentException exception) {
            return false;
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Could not verify the Razorpay signature.", exception);
        }
    }

    private void requireApiCredentials() {
        if (keyId.isBlank() || keySecret.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Razorpay checkout is not configured. Set RAZORPAY_KEY_ID and RAZORPAY_KEY_SECRET.");
        }
    }

    private ResponseStatusException gatewayUnavailable() {
        return new ResponseStatusException(HttpStatus.BAD_GATEWAY,
                "Razorpay could not complete the request. No enrollment was granted.");
    }

    public record GatewayOrder(String id, long amountPaise, String currency) {
    }

    public record GatewayPayment(String id, String orderId, long amountPaise, String currency, String status) {
    }
}
