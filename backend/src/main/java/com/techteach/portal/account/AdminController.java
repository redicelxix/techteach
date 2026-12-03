package com.techteach.portal.account;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/admin/teachers")
public class AdminController {
    private final UserAccountRepository users;

    public AdminController(UserAccountRepository users) {
        this.users = users;
    }

    @GetMapping("/pending")
    public List<AdminAccountView> pendingTeachers() {
        return users.findAllByRoleAndStatus(AccountRole.TEACHER, AccountStatus.PENDING_APPROVAL).stream()
                .map(AdminAccountView::from)
                .toList();
    }

    @PostMapping("/{id}/approve")
    @Transactional
    public AdminAccountView approveTeacher(@PathVariable long id) {
        UserAccount teacher = users.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher account not found."));
        if (teacher.getRole() != AccountRole.TEACHER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only teacher accounts can be approved here.");
        }
        teacher.setStatus(AccountStatus.ACTIVE);
        return AdminAccountView.from(teacher);
    }

    public record AdminAccountView(long id, String fullName, String email, AccountStatus status) {
        static AdminAccountView from(UserAccount account) {
            return new AdminAccountView(account.getId(), account.getFullName(), account.getEmail(), account.getStatus());
        }
    }
}
