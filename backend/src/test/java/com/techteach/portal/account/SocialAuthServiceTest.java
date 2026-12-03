package com.techteach.portal.account;

import com.techteach.portal.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import org.mockito.ArgumentCaptor;

import static com.techteach.portal.account.AuthDtos.AuthResponse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SocialAuthServiceTest {
    private SocialIdentityVerifier verifier;
    private SocialIdentityRepository identities;
    private UserAccountRepository users;
    private AuthService authService;
    private SocialAuthService socialAuthService;

    @BeforeEach
    void setUp() {
        verifier = mock(SocialIdentityVerifier.class);
        identities = mock(SocialIdentityRepository.class);
        users = mock(UserAccountRepository.class);
        authService = mock(AuthService.class);
        when(verifier.provider()).thenReturn(SocialProvider.GOOGLE);
        socialAuthService = new SocialAuthService(List.of(verifier), identities, users, authService);
    }

    @Test
    void verifiedGoogleEmailLinksToExistingMatchingAccount() {
        UserAccount account = new UserAccount("Learner", "learner@example.com", "hash",
                AccountRole.STUDENT, AccountStatus.ACTIVE);
        AuthResponse expected = new AuthResponse("token", "Bearer", 3600, null, null);
        when(verifier.verify("credential")).thenReturn(new VerifiedSocialProfile(
                "google-user", "Learner", "Learner@Example.com", true));
        when(identities.findByProviderAndProviderUserId(SocialProvider.GOOGLE, "google-user"))
                .thenReturn(Optional.empty());
        when(users.findByEmailIgnoreCase("learner@example.com")).thenReturn(Optional.of(account));
        when(authService.createSession(account)).thenReturn(expected);

        AuthResponse actual = socialAuthService.authenticate(
                new SocialLoginRequest(SocialProvider.GOOGLE, AccountRole.STUDENT, "credential"));

        assertSame(expected, actual);
        verify(identities).save(any(SocialIdentity.class));
    }

    @Test
    void unverifiedFacebookEmailCannotLinkToExistingAccount() {
        when(verifier.provider()).thenReturn(SocialProvider.FACEBOOK);
        socialAuthService = new SocialAuthService(List.of(verifier), identities, users, authService);
        when(verifier.verify("credential")).thenReturn(new VerifiedSocialProfile(
                "facebook-user", "Learner", "learner@example.com", false));
        when(identities.findByProviderAndProviderUserId(SocialProvider.FACEBOOK, "facebook-user"))
                .thenReturn(Optional.empty());
        when(users.findByEmailIgnoreCase("learner@example.com")).thenReturn(Optional.of(
                new UserAccount("Learner", "learner@example.com", "hash",
                        AccountRole.STUDENT, AccountStatus.ACTIVE)));

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> socialAuthService.authenticate(
                        new SocialLoginRequest(SocialProvider.FACEBOOK, AccountRole.STUDENT, "credential")));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verify(identities, never()).save(any(SocialIdentity.class));
        verify(authService, never()).createSession(any(UserAccount.class));
    }

    @Test
    void verifiedGoogleEmailDoesNotAutoLinkToAccountCreatedWithUnverifiedFacebookEmail() {
        UserAccount account = new UserAccount("Learner", "learner@example.com", null,
                AccountRole.STUDENT, AccountStatus.ACTIVE);
        ReflectionTestUtils.setField(account, "id", 1L);
        when(verifier.verify("credential")).thenReturn(new VerifiedSocialProfile(
                "google-user", "Learner", "learner@example.com", true));
        when(identities.findByProviderAndProviderUserId(SocialProvider.GOOGLE, "google-user"))
                .thenReturn(Optional.empty());
        when(users.findByEmailIgnoreCase("learner@example.com")).thenReturn(Optional.of(account));
        when(identities.existsByUser_IdAndProvider(1L, SocialProvider.FACEBOOK)).thenReturn(true);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> socialAuthService.authenticate(
                        new SocialLoginRequest(SocialProvider.GOOGLE, AccountRole.STUDENT, "credential")));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verify(identities, never()).save(any(SocialIdentity.class));
    }

    @Test
    void newTeacherSocialAccountIsCreatedPendingApprovalWithoutPassword() {
        when(verifier.verify("credential")).thenReturn(new VerifiedSocialProfile(
                "google-teacher", "Teacher", "teacher@example.com", true));
        when(identities.findByProviderAndProviderUserId(SocialProvider.GOOGLE, "google-teacher"))
                .thenReturn(Optional.empty());
        when(users.findByEmailIgnoreCase("teacher@example.com")).thenReturn(Optional.empty());
        when(users.save(any(UserAccount.class))).thenAnswer(invocation -> {
            UserAccount account = invocation.getArgument(0);
            ReflectionTestUtils.setField(account, "id", 1L);
            return account;
        });
        when(identities.save(any(SocialIdentity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AuthResponse response = socialAuthService.authenticate(
                new SocialLoginRequest(SocialProvider.GOOGLE, AccountRole.TEACHER, "credential"));

        assertNull(response.token());
        assertEquals(AccountStatus.PENDING_APPROVAL, response.user().status());
        ArgumentCaptor<UserAccount> accountCaptor = ArgumentCaptor.forClass(UserAccount.class);
        verify(users).save(accountCaptor.capture());
        assertNull(accountCaptor.getValue().getPasswordHash());
        verify(authService, never()).createSession(any(UserAccount.class));
    }

    @Test
    void passwordLoginRejectsSocialOnlyAccountWithoutCallingPasswordEncoder() {
        UserAccountRepository accountRepository = mock(UserAccountRepository.class);
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        JwtService jwtService = mock(JwtService.class);
        UserAccount account = new UserAccount("Learner", "learner@example.com", null,
                AccountRole.STUDENT, AccountStatus.ACTIVE);
        when(accountRepository.findByEmailIgnoreCase("learner@example.com")).thenReturn(Optional.of(account));
        AuthService passwordAuthService = new AuthService(accountRepository, passwordEncoder, jwtService);

        assertThrows(ResponseStatusException.class,
                () -> passwordAuthService.login(
                        new AuthDtos.LoginRequest("learner@example.com", "not-a-password"), AccountRole.STUDENT));

        verify(passwordEncoder, never()).matches(any(CharSequence.class), any(String.class));
    }
}
