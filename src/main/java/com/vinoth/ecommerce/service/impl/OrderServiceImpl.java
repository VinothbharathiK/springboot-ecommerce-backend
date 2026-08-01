package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.CartNotFoundException;
import com.vinoth.ecommerce.exception.OrderNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.CartRepository;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import com.vinoth.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;

    @Override
    public OrderDetails createOrder(Long userId, OrderDetails order) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        order.setUser(user);
        order.setCart(resolveCart(userId, order));

        return orderRepository.save(order);
    }

    @Override
    public List<OrderDetails> getAllOrders(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return orderRepository.findByUserUserId(userId);
    }

    @Override
    public OrderDetails getOrderById(Long userId, Long orderId) {

        OrderDetails order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Order does not belong to this user");
        }

        return order;
    }

    @Override
    public OrderDetails updateOrder(Long userId, Long orderId, OrderDetails updatedOrder) {

        OrderDetails order = getOrderById(userId, orderId);

        if (updatedOrder.getCart() != null) {
            order.setCart(resolveCart(userId, updatedOrder));
        }

        return orderRepository.save(order);
    }

    @Override
    public void deleteOrder(Long userId, Long orderId) {

        OrderDetails order = getOrderById(userId, orderId);

        orderRepository.delete(order);
    }

    private Cart resolveCart(Long userId, OrderDetails order) {
        Long cartId = order.getCart() == null ? null : order.getCart().getCartId();

        Cart cart = cartId == null
                ? cartRepository.findByUserUserId(userId).orElseThrow(() -> new CartNotFoundException(null))
                : cartRepository.findById(cartId).orElseThrow(() -> new CartNotFoundException(cartId));

        if (!cart.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Cart does not belong to this user");
        }

        return cart;
    }
}
