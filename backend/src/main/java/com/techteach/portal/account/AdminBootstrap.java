package com.techteach.portal.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Locale;

@Configuration
public class AdminBootstrap {
    @Bean
    ApplicationRunner bootstrapAdmin(UserAccountRepository users, PasswordEncoder passwordEncoder,
                                     @Value("${app.admin.email:}") String adminEmail,
                                     @Value("${app.admin.password:}") String adminPassword) {
        return args -> {
            if (adminEmail.isBlank() && adminPassword.isBlank()) {
                return;
            }
            if (adminEmail.isBlank() || adminPassword.length() < 12) {
                throw new IllegalStateException(
                        "Set both ADMIN_EMAIL and an ADMIN_PASSWORD of at least 12 characters to bootstrap an administrator.");
            }
            String email = adminEmail.trim().toLowerCase(Locale.ROOT);
            if (!users.existsByEmailIgnoreCase(email)) {
                users.save(new UserAccount("TechTeach Administrator", email,
                        passwordEncoder.encode(adminPassword), AccountRole.ADMIN, AccountStatus.ACTIVE));
            }
        };
    }
}
