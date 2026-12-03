package com.techteach.portal.account;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.techteach.portal.account.AuthDtos.AuthResponse;

@RestController
@RequestMapping("/auth/social")
public class SocialAuthController {
    private final SocialAuthService socialAuthService;

    public SocialAuthController(SocialAuthService socialAuthService) {
        this.socialAuthService = socialAuthService;
    }

    @PostMapping
    public AuthResponse authenticate(@Valid @RequestBody SocialLoginRequest request) {
        return socialAuthService.authenticate(request);
    }
}
