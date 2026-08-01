package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Payment;

import java.util.List;

public interface PaymentService {

    Payment addPayment(Long userId, Payment payment);

    List<Payment> getAllPayments(Long userId);

    Payment getPaymentById(Long userId, Long paymentId);

    Payment updatePayment(Long userId, Long paymentId, Payment updatedPayment);

    void deletePayment(Long userId, Long paymentId);
}
