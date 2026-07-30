package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.repository.CartRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public Cart createCart(Cart cart) {

        Long userId = cart.getUser().getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        cart.setUser(user);

        return cartRepository.save(cart);
    }

    public Cart getCartById(Long cartId) {
        return cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    public Cart updateCart(Long cartId, Cart updatedCart) {

        Cart cart = getCartById(cartId);

        cart.setProducts(updatedCart.getProducts());

        return cartRepository.save(cart);
    }

    public void deleteCart(Long cartId) {

        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));

        User user = cart.getUser();
        user.setCart(null);      // Break the relationship

        userRepository.save(user);

        cartRepository.delete(cart);
    }
}
