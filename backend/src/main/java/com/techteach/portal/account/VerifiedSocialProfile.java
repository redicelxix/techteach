package com.techteach.portal.account;

public record VerifiedSocialProfile(
        String providerUserId,
        String fullName,
        String email,
        boolean emailVerified) {
}
