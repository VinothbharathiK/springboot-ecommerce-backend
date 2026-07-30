package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Payment;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.PaymentNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.PaymentRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public Payment addPayment(Long userId, Payment payment) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        payment.setUser(user);

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return paymentRepository.findByUserUserId(userId);
    }

    public Payment getPaymentById(Long userId, Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(paymentId));

        if (!payment.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Payment does not belong to this user");
        }

        return payment;
    }

    public Payment updatePayment(Long userId, Long paymentId, Payment updatedPayment) {

        Payment payment = getPaymentById(userId, paymentId);

        payment.setMethod(updatedPayment.getMethod());
        payment.setAmount(updatedPayment.getAmount());

        return paymentRepository.save(payment);
    }

    public void deletePayment(Long userId, Long paymentId) {

        Payment payment = getPaymentById(userId, paymentId);

        paymentRepository.delete(payment);
    }
}