package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Payment;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.repository.PaymentRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public Payment addPayment(Payment payment) {

        Long userId = payment.getUser().getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        payment.setUser(user);

        return paymentRepository.save(payment);
    }

    public Payment getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment updatePayment(Long paymentId, Payment updatedPayment) {

        Payment payment = getPaymentById(paymentId);

        payment.setMethod(updatedPayment.getMethod());
        payment.setAmount(updatedPayment.getAmount());

        return paymentRepository.save(payment);
    }

    public void deletePayment(Long paymentId) {

        if (!paymentRepository.existsById(paymentId)) {
            throw new RuntimeException("Payment not found");
        }

        paymentRepository.deleteById(paymentId);
    }
}