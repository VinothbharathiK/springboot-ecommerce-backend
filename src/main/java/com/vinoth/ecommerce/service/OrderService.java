package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.OrderDetails;

import java.util.List;

public interface OrderService {

    OrderDetails createOrder(Long userId, OrderDetails order);

    List<OrderDetails> getAllOrders(Long userId);

    OrderDetails getOrderById(Long userId, Long orderId);

    OrderDetails updateOrder(Long userId, Long orderId, OrderDetails updatedOrder);

    void deleteOrder(Long userId, Long orderId);
}
