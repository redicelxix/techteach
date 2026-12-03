package com.techteach.portal.account;

public interface SocialIdentityVerifier {
    SocialProvider provider();

    VerifiedSocialProfile verify(String credential);
}
