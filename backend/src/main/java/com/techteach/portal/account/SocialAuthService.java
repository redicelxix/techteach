package com.techteach.portal.account;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static com.techteach.portal.account.AuthDtos.AuthResponse;

@Service
public class SocialAuthService {
    private final Map<SocialProvider, SocialIdentityVerifier> verifiers;
    private final SocialIdentityRepository identities;
    private final UserAccountRepository users;
    private final AuthService authService;

    public SocialAuthService(List<SocialIdentityVerifier> verifiers, SocialIdentityRepository identities,
                             UserAccountRepository users, AuthService authService) {
        this.verifiers = new EnumMap<>(SocialProvider.class);
        verifiers.forEach(verifier -> this.verifiers.put(verifier.provider(), verifier));
        this.identities = identities;
        this.users = users;
        this.authService = authService;
    }

    @Transactional
    public AuthResponse authenticate(SocialLoginRequest request) {
        if (request.role() == AccountRole.ADMIN) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Social sign-in is not available for administrators.");
        }
        SocialIdentityVerifier verifier = verifiers.get(request.provider());
        if (verifier == null) {
            throw new IllegalStateException("Social sign-in provider is not configured.");
        }
        VerifiedSocialProfile profile = verifier.verify(request.credential());
        UserAccount account = identities.findByProviderAndProviderUserId(request.provider(), profile.providerUserId())
                .map(SocialIdentity::getUser)
                .orElseGet(() -> findOrCreateAccount(request, profile));
        if (account.getRole() != request.role()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "This social account is registered as a " + account.getRole().name().toLowerCase(Locale.ROOT) + " account.");
        }
        if (account.getStatus() == AccountStatus.PENDING_APPROVAL) {
            return new AuthResponse(null, null, 0, AuthDtos.AccountProfile.from(account),
                    "Teacher account submitted for approval. You can sign in once it is approved.");
        }
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This account is currently unavailable.");
        }
        return authService.createSession(account);
    }

    private UserAccount findOrCreateAccount(SocialLoginRequest request, VerifiedSocialProfile profile) {
        String email = profile.email().trim().toLowerCase(Locale.ROOT);
        if (!email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "The social provider returned an invalid email address.");
        }
        UserAccount account = users.findByEmailIgnoreCase(email).orElse(null);
        if (account != null) {
            if (!profile.emailVerified()
                    || identities.existsByUser_IdAndProvider(account.getId(), SocialProvider.FACEBOOK)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "This social sign-in cannot be linked automatically. Sign in with your existing TechTeach account.");
            }
            if (account.getRole() != request.role()) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                        "This email already belongs to a different account type.");
            }
        } else {
            String fullName = profile.fullName() == null || profile.fullName().isBlank()
                    ? email.substring(0, email.indexOf('@'))
                    : profile.fullName().trim();
            if (fullName.length() > 100) {
                fullName = fullName.substring(0, 100);
            }
            AccountStatus status = request.role() == AccountRole.TEACHER
                    ? AccountStatus.PENDING_APPROVAL
                    : AccountStatus.ACTIVE;
            account = users.save(new UserAccount(fullName, email, null, request.role(), status));
        }
        identities.save(new SocialIdentity(account, request.provider(), profile.providerUserId()));
        return account;
    }
}
