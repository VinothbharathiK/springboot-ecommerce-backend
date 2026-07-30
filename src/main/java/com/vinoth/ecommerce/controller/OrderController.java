package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderDetails createOrder(@RequestBody OrderDetails order) {
        return orderService.createOrder(order);
    }

    @GetMapping("/{orderId}")
    public OrderDetails getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }

    @PutMapping("/{orderId}")
    public OrderDetails updateOrder(@PathVariable Long orderId,
                                    @RequestBody OrderDetails order) {
        return orderService.updateOrder(orderId, order);
    }

    @DeleteMapping("/{orderId}")
    public void deleteOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
    }
}