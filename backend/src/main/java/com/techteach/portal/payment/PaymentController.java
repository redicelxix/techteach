package com.techteach.portal.payment;

import com.techteach.portal.account.UserAccount;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import static com.techteach.portal.payment.PaymentDtos.*;

@Validated
@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService payments;
    private final RazorpayGateway gateway;

    public PaymentController(PaymentService payments, RazorpayGateway gateway) {
        this.payments = payments;
        this.gateway = gateway;
    }

    @PostMapping("/create-order")
    public CheckoutOrder createOrder(@AuthenticationPrincipal UserAccount user) {
        return payments.createOrder(user);
    }

    @PostMapping("/verify")
    public VerificationResponse verify(@AuthenticationPrincipal UserAccount user,
                                       @Valid @RequestBody VerifyRequest request) {
        return payments.verify(user, request);
    }

    @RequestMapping(value = "/webhook", method = RequestMethod.POST)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void webhook(@RequestBody String rawBody,
                        @RequestHeader(value = "X-Razorpay-Signature", required = false) String signature) {
        if (!gateway.verifyWebhookSignature(rawBody, signature)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Razorpay webhook signature is invalid.");
        }
        payments.handleWebhook(rawBody);
    }
}
