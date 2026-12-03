package com.techteach.portal.account;

import com.techteach.portal.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import static com.techteach.portal.account.AuthDtos.*;

@Service
public class AuthService {
    private final UserAccountRepository users;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserAccountRepository users, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request, AccountRole role) {
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must be no more than 72 UTF-8 bytes.");
        }
        String email = normalizeEmail(request.email());
        if (users.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }
        AccountStatus status = role == AccountRole.TEACHER
                ? AccountStatus.PENDING_APPROVAL
                : AccountStatus.ACTIVE;
        UserAccount account = users.save(new UserAccount(
                request.fullName().trim(), email, passwordEncoder.encode(request.password()), role, status));
        if (status == AccountStatus.PENDING_APPROVAL) {
            return new AuthResponse(null, null, 0, AccountProfile.from(account),
                    "Teacher account submitted for approval. You can sign in once it is approved.");
        }
        return createSession(account);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request, AccountRole requiredRole) {
        UserAccount account = users.findByEmailIgnoreCase(normalizeEmail(request.email()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email or password is incorrect."));
        if (account.getPasswordHash() == null
                || !passwordEncoder.matches(request.password(), account.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email or password is incorrect.");
        }
        if (account.getRole() != requiredRole) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "This account belongs to the " + account.getRole().name().toLowerCase(Locale.ROOT) + " sign-in.");
        }
        if (account.getStatus() == AccountStatus.PENDING_APPROVAL) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Your teacher account is awaiting approval.");
        }
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This account is currently unavailable.");
        }
        return createSession(account);
    }

    AuthResponse createSession(UserAccount account) {
        String token = jwtService.issue(account);
        return new AuthResponse(token, "Bearer", jwtService.expirationSeconds(), AccountProfile.from(account), null);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
