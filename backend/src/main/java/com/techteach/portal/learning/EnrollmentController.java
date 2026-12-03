package com.techteach.portal.learning;

import com.techteach.portal.account.AccountRole;
import com.techteach.portal.account.UserAccount;
import com.techteach.portal.course.Course;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {
    private final EnrollmentRepository enrollments;

    public EnrollmentController(EnrollmentRepository enrollments) {
        this.enrollments = enrollments;
    }

    @GetMapping("/my-courses")
    public List<EnrolledCourse> myCourses(@AuthenticationPrincipal UserAccount user) {
        if (user.getRole() != AccountRole.STUDENT) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only students can view enrollments.");
        }
        return enrollments.findAllByUserId(user.getId()).stream()
                .map(enrollment -> EnrolledCourse.from(enrollment.getCourse(), enrollment.getEnrolledAt()))
                .toList();
    }

    public record EnrolledCourse(String id, String title, String category, String teacherName,
                                 long pricePaise, LocalDateTime enrolledAt) {
        static EnrolledCourse from(Course course, LocalDateTime enrolledAt) {
            return new EnrolledCourse(course.getId(), course.getTitle(), course.getCategory(),
                    course.getTeacherName(), course.getPricePaise(), enrolledAt);
        }
    }
}
