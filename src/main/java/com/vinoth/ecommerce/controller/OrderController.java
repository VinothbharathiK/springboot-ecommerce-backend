package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userId}/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderDetails createOrder(@PathVariable Long userId,
                                    @RequestBody OrderDetails order) {
        return orderService.createOrder(userId, order);
    }

    @GetMapping
    public List<OrderDetails> getAllOrders(@PathVariable Long userId) {
        return orderService.getAllOrders(userId);
    }

    @GetMapping("/{orderId}")
    public OrderDetails getOrderById(@PathVariable Long userId,
                                     @PathVariable Long orderId) {
        return orderService.getOrderById(userId, orderId);
    }

    @PutMapping("/{orderId}")
    public OrderDetails updateOrder(@PathVariable Long userId,
                                    @PathVariable Long orderId,
                                    @RequestBody OrderDetails order) {
        return orderService.updateOrder(userId, orderId, order);
    }

    @DeleteMapping("/{orderId}")
    public void deleteOrder(@PathVariable Long userId,
                            @PathVariable Long orderId) {
        orderService.deleteOrder(userId, orderId);
    }
}