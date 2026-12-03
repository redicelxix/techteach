package com.techteach.portal.account;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SocialLoginRequest(
        @NotNull SocialProvider provider,
        @NotNull AccountRole role,
        @NotBlank @Size(max = 4096) String credential) {
}
