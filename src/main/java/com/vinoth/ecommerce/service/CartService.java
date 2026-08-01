package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Cart;

public interface CartService {

    Cart createCart(Cart cart);

    Cart getCartById(Long cartId);

    Cart updateCart(Long cartId, Cart updatedCart);

    void deleteCart(Long cartId);
}
