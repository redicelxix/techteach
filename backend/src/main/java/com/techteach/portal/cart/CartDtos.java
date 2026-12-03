package com.techteach.portal.cart;

import com.techteach.portal.course.Course;

import java.util.List;

public final class CartDtos {
    private CartDtos() {
    }

    public record AddItemRequest(String courseId) {
    }

    public record CartCourse(String id, String title, String teacherName, long pricePaise, String currency) {
        static CartCourse from(Course course) {
            return new CartCourse(course.getId(), course.getTitle(), course.getTeacherName(),
                    course.getPricePaise(), "INR");
        }
    }

    public record CartResponse(List<CartCourse> items, long subtotalPaise, String currency) {
    }
}
