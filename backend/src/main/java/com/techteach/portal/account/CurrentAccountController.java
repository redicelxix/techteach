package com.techteach.portal.account;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.techteach.portal.account.AuthDtos.AccountProfile;

@RestController
@RequestMapping("/auth")
public class CurrentAccountController {
    @GetMapping("/me")
    public AccountProfile currentAccount(@AuthenticationPrincipal UserAccount account) {
        return new AccountProfile(account.getId(), account.getFullName(), account.getEmail(),
                account.getRole(), account.getStatus());
    }
}
