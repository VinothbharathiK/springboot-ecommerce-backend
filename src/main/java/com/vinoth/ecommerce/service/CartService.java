package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Cart;

public interface CartService {

    Cart createCart(Long userId, Cart cart);

    Cart getCartById(Long userId, Long cartId);

    Cart updateCart(Long userId, Long cartId, Cart updatedCart);

    void deleteCart(Long userId, Long cartId);
}
