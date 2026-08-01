package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.PaymentDto;
import com.vinoth.ecommerce.entity.Payment;
import com.vinoth.ecommerce.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/users/{userId}/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentDto addPayment(@PathVariable Long userId,
                                 @RequestBody Payment payment) {
        return DtoMapper.toPaymentDto(paymentService.addPayment(userId, payment));
    }

    @GetMapping("/{paymentId}")
    public PaymentDto getPaymentById(@PathVariable Long userId,
                                     @PathVariable Long paymentId) {
        return DtoMapper.toPaymentDto(paymentService.getPaymentById(userId, paymentId));
    }


}
