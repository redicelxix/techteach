package com.techteach.portal.cart;

import com.techteach.portal.account.AccountRole;
import com.techteach.portal.account.UserAccount;
import com.techteach.portal.course.Course;
import com.techteach.portal.course.CourseRepository;
import com.techteach.portal.learning.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static com.techteach.portal.cart.CartDtos.*;

@Service
public class CartService {
    private final CartItemRepository cartItems;
    private final CourseRepository courses;
    private final EnrollmentRepository enrollments;

    public CartService(CartItemRepository cartItems, CourseRepository courses, EnrollmentRepository enrollments) {
        this.cartItems = cartItems;
        this.courses = courses;
        this.enrollments = enrollments;
    }

    @Transactional(readOnly = true)
    public CartResponse getCart(UserAccount user) {
        requireStudent(user);
        List<CartCourse> items = cartItems.findAllByUserIdOrderByAddedAtAsc(user.getId()).stream()
                .map(item -> CartCourse.from(item.getCourse())).toList();
        return response(items);
    }

    @Transactional
    public CartResponse addItem(UserAccount user, String courseId) {
        requireStudent(user);
        if (courseId == null || courseId.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A course ID is required.");
        }
        Course course = courses.findById(courseId)
                .filter(Course::isActive)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found."));
        if (enrollments.existsByUserIdAndCourseId(user.getId(), courseId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You are already enrolled in this course.");
        }
        if (cartItems.findByUserIdAndCourseId(user.getId(), courseId).isEmpty()) {
            cartItems.save(new CartItem(user, course));
        }
        return getCart(user);
    }

    @Transactional
    public CartResponse removeItem(UserAccount user, String courseId) {
        requireStudent(user);
        cartItems.findByUserIdAndCourseId(user.getId(), courseId)
                .ifPresent(cartItems::delete);
        return getCart(user);
    }

    private CartResponse response(List<CartCourse> items) {
        long subtotal = items.stream().mapToLong(CartCourse::pricePaise).reduce(0L, Math::addExact);
        return new CartResponse(items, subtotal, "INR");
    }

    private void requireStudent(UserAccount user) {
        if (user.getRole() != AccountRole.STUDENT) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only student accounts can use the course cart.");
        }
    }
}
