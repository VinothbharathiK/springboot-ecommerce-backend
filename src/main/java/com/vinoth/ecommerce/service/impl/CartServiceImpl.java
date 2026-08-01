package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.entity.Product;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.CartNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.CartRepository;
import com.vinoth.ecommerce.repository.ProductRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import com.vinoth.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public Cart createCart(Long userId, Cart cart) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        cart.setUser(user);
        cart.setProducts(loadProducts(cart));
        updateTotalAmount(cart);

        return cartRepository.save(cart);
    }

    @Override
    public Cart getCartById(Long userId, Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException(cartId));

        if (!cart.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Cart does not belong to this user");
        }

        return cart;
    }

    @Override
    public Cart updateCart(Long userId, Long cartId, Cart updatedCart) {

        Cart cart = getCartById(userId, cartId);

        cart.setProducts(loadProducts(updatedCart));
        updateTotalAmount(cart);

        return cartRepository.save(cart);
    }

    @Override
    public void deleteCart(Long userId, Long cartId) {

        Cart cart = getCartById(userId, cartId);

        User user = cart.getUser();
        user.setCart(null);

        userRepository.save(user);

        cartRepository.delete(cart);
    }

    private List<Product> loadProducts(Cart cart) {
        if (cart.getProducts() == null || cart.getProducts().isEmpty()) {
            return List.of();
        }

        List<Long> productIds = cart.getProducts()
                .stream()
                .map(Product::getProductId)
                .toList();

        return productRepository.findAllById(productIds);
    }

    private void updateTotalAmount(Cart cart) {
        double totalAmount = cart.getProducts()
                .stream()
                .map(Product::getPrice)
                .filter(price -> price != null)
                .mapToDouble(Double::doubleValue)
                .sum();

        cart.setTotalAmount(totalAmount);
    }
}
