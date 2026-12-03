package com.techteach.portal.cart;

import com.techteach.portal.account.UserAccount;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.techteach.portal.cart.CartDtos.*;

@Validated
@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public CartResponse getCart(@AuthenticationPrincipal UserAccount user) {
        return cartService.getCart(user);
    }

    @PostMapping("/items")
    public CartResponse addItem(@AuthenticationPrincipal UserAccount user, @Valid @RequestBody AddItemRequest request) {
        return cartService.addItem(user, request.courseId());
    }

    @DeleteMapping("/items/{courseId}")
    public CartResponse removeItem(@AuthenticationPrincipal UserAccount user,
                                   @PathVariable @NotBlank String courseId) {
        return cartService.removeItem(user, courseId);
    }
}
