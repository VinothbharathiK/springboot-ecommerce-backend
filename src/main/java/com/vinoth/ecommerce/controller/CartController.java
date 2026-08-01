package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.CartDto;
import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public CartDto createCart(@RequestBody Cart cart) {
        return DtoMapper.toCartDto(cartService.createCart(cart));
    }

    @GetMapping("/{cartId}")
    public CartDto getCartById(@PathVariable Long cartId) {
        return DtoMapper.toCartDto(cartService.getCartById(cartId));
    }

    @PutMapping("/{cartId}")
    public CartDto updateCart(@PathVariable Long cartId,
                              @RequestBody Cart cart) {
        return DtoMapper.toCartDto(cartService.updateCart(cartId, cart));
    }

    @DeleteMapping("/{cartId}")
    public void deleteCart(@PathVariable Long cartId) {
        cartService.deleteCart(cartId);
    }
}
