package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.OrderDetailsDto;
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
    public OrderDetailsDto createOrder(@PathVariable Long userId,
                                       @RequestBody OrderDetails order) {
        return DtoMapper.toOrderDetailsDto(orderService.createOrder(userId, order));
    }

    @GetMapping
    public List<OrderDetailsDto> getAllOrders(@PathVariable Long userId) {
        return orderService.getAllOrders(userId)
                .stream()
                .map(DtoMapper::toOrderDetailsDto)
                .toList();
    }

    @GetMapping("/{orderId}")
    public OrderDetailsDto getOrderById(@PathVariable Long userId,
                                        @PathVariable Long orderId) {
        return DtoMapper.toOrderDetailsDto(orderService.getOrderById(userId, orderId));
    }

    @PutMapping("/{orderId}")
    public OrderDetailsDto updateOrder(@PathVariable Long userId,
                                       @PathVariable Long orderId,
                                       @RequestBody OrderDetails order) {
        return DtoMapper.toOrderDetailsDto(orderService.updateOrder(userId, orderId, order));
    }

    @DeleteMapping("/{orderId}")
    public void deleteOrder(@PathVariable Long userId,
                            @PathVariable Long orderId) {
        orderService.deleteOrder(userId, orderId);
    }
}
