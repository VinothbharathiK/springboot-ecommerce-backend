package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.Product;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.OrderNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.ProductRepository;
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
    private final ProductRepository productRepository;

    @Override
    public OrderDetails createOrder(Long userId, OrderDetails order) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        List<Long> productIds = order.getProducts()
                .stream()
                .map(Product::getProductId)
                .toList();

        List<Product> products = productRepository.findAllById(productIds);

        order.setUser(user);
        order.setProducts(products);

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

        order.setOrderAmount(updatedOrder.getOrderAmount());
        order.setOrderDate(updatedOrder.getOrderDate());

        if (updatedOrder.getProducts() != null && !updatedOrder.getProducts().isEmpty()) {

            List<Long> productIds = updatedOrder.getProducts()
                    .stream()
                    .map(Product::getProductId)
                    .toList();

            List<Product> products = productRepository.findAllById(productIds);

            order.setProducts(products);
        }

        return orderRepository.save(order);
    }

    @Override
    public void deleteOrder(Long userId, Long orderId) {

        OrderDetails order = getOrderById(userId, orderId);

        orderRepository.delete(order);
    }
}
