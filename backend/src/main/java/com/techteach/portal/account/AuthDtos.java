package com.techteach.portal.account;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class AuthDtos {
    private AuthDtos() {
    }

    public record RegisterRequest(
            @NotBlank @Size(max = 100) String fullName,
            @NotBlank @Email @Size(max = 150) String email,
            @NotBlank @Size(min = 10, max = 72) String password) {
    }

    public record LoginRequest(
            @NotBlank @Email @Size(max = 150) String email,
            @NotBlank @Size(max = 72) String password) {
    }

    public record AuthResponse(String token, String tokenType, long expiresInSeconds,
                               AccountProfile user, String message) {
    }

    public record AccountProfile(long id, String fullName, String email, AccountRole role,
                                 AccountStatus status) {
        static AccountProfile from(UserAccount account) {
            return new AccountProfile(account.getId(), account.getFullName(), account.getEmail(),
                    account.getRole(), account.getStatus());
        }
    }
}
