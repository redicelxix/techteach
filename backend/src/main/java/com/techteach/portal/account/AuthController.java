package com.techteach.portal.account;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.techteach.portal.account.AuthDtos.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/student/register")
    public AuthResponse registerStudent(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, AccountRole.STUDENT);
    }

    @PostMapping("/teacher/register")
    public AuthResponse registerTeacher(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, AccountRole.TEACHER);
    }

    @PostMapping("/student/login")
    public AuthResponse loginStudent(@Valid @RequestBody LoginRequest request) {
        return authService.login(request, AccountRole.STUDENT);
    }

    @PostMapping("/teacher/login")
    public AuthResponse loginTeacher(@Valid @RequestBody LoginRequest request) {
        return authService.login(request, AccountRole.TEACHER);
    }

    @PostMapping("/admin/login")
    public AuthResponse loginAdmin(@Valid @RequestBody LoginRequest request) {
        return authService.login(request, AccountRole.ADMIN);
    }
}
