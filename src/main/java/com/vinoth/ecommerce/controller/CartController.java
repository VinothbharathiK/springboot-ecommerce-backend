package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.CartDto;
import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{userId}/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public CartDto createCart(@PathVariable Long userId,
                              @RequestBody Cart cart) {
        return DtoMapper.toCartDto(cartService.createCart(userId, cart));
    }

    @GetMapping("/{cartId}")
    public CartDto getCartById(@PathVariable Long userId,
                               @PathVariable Long cartId) {
        return DtoMapper.toCartDto(cartService.getCartById(userId, cartId));
    }

    @PutMapping("/{cartId}")
    public CartDto updateCart(@PathVariable Long userId,
                              @PathVariable Long cartId,
                              @RequestBody Cart cart) {
        return DtoMapper.toCartDto(cartService.updateCart(userId, cartId, cart));
    }

    @DeleteMapping("/{cartId}")
    public void deleteCart(@PathVariable Long userId,
                           @PathVariable Long cartId) {
        cartService.deleteCart(userId, cartId);
    }
}
