package com.techteach.portal.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Component
public class GoogleIdentityVerifier implements SocialIdentityVerifier {
    private final String clientId;
    private final JwtDecoder jwtDecoder = NimbusJwtDecoder
            .withJwkSetUri("https://www.googleapis.com/oauth2/v3/certs")
            .build();

    public GoogleIdentityVerifier(@Value("${app.social.google-client-id:}") String clientId) {
        this.clientId = clientId;
    }

    @Override
    public SocialProvider provider() {
        return SocialProvider.GOOGLE;
    }

    @Override
    public VerifiedSocialProfile verify(String credential) {
        if (clientId.isBlank()) {
            throw new IllegalStateException("Set GOOGLE_CLIENT_ID to enable Google sign-in.");
        }
        Jwt token;
        try {
            token = jwtDecoder.decode(credential);
        } catch (JwtException exception) {
            throw new ResponseStatusException(UNAUTHORIZED, "Google sign-in credential is invalid or expired.");
        }
        List<String> audiences = token.getAudience();
        String issuer = token.getIssuer() == null ? "" : token.getIssuer().toString();
        if (!audiences.contains(clientId)
                || !("https://accounts.google.com".equals(issuer)
                || "accounts.google.com".equals(issuer))
                || !Boolean.TRUE.equals(token.getClaim("email_verified"))) {
            throw new ResponseStatusException(UNAUTHORIZED,
                    "Google sign-in must use a verified email address for this application.");
        }
        String subject = token.getSubject();
        String email = token.getClaimAsString("email");
        String fullName = token.getClaimAsString("name");
        if (subject == null || subject.isBlank() || email == null || email.isBlank()) {
            throw new ResponseStatusException(UNAUTHORIZED, "Google did not provide a usable account profile.");
        }
        return new VerifiedSocialProfile(subject, fullName, email, true);
    }
}
