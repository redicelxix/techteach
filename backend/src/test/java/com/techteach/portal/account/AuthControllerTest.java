package com.techteach.portal.account;

import org.junit.jupiter.api.Test;

import static com.techteach.portal.account.AuthDtos.AuthResponse;
import static com.techteach.portal.account.AuthDtos.LoginRequest;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AuthControllerTest {
    @Test
    void adminLoginAuthenticatesWithAdministratorRole() {
        AuthService authService = mock(AuthService.class);
        AuthController controller = new AuthController(authService);
        LoginRequest request = new LoginRequest("admin@example.com", "secure-password");
        AuthResponse expected = new AuthResponse("token", "Bearer", 3600, null, null);
        when(authService.login(request, AccountRole.ADMIN)).thenReturn(expected);

        AuthResponse actual = controller.loginAdmin(request);

        assertSame(expected, actual);
        verify(authService).login(request, AccountRole.ADMIN);
    }
}
