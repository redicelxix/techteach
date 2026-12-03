package com.techteach.portal.cart;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findAllByUserIdOrderByAddedAtAsc(Long userId);
    Optional<CartItem> findByIdAndUserId(Long id, Long userId);
    Optional<CartItem> findByUserIdAndCourseId(Long userId, String courseId);
    void deleteAllByUserId(Long userId);
    void deleteAllByUserIdAndCourseIdIn(Long userId, List<String> courseIds);
}
