package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.Payment;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.OrderNotFoundException;
import com.vinoth.ecommerce.exception.PaymentNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.PaymentRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import com.vinoth.ecommerce.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Payment addPayment(Long userId, Payment payment) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        OrderDetails order = resolveOrder(userId, payment);
        LocalDateTime paymentDate = LocalDateTime.now();

        payment.setUser(user);
        payment.setOrderDetails(order);
        payment.setAmount(orderTotal(order));
        payment.setPaymentDate(paymentDate);

        order.setPayment(payment);
        order.setOrderDate(paymentDate.toLocalDate());

        return paymentRepository.save(payment);
    }

    @Override
    public List<Payment> getAllPayments(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return paymentRepository.findByUserUserId(userId);
    }

    @Override
    public Payment getPaymentById(Long userId, Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(paymentId));

        if (!payment.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Payment does not belong to this user");
        }

        return payment;
    }




    private OrderDetails resolveOrder(Long userId, Payment payment) {
        Long orderNo = payment.getOrderDetails() == null ? null : payment.getOrderDetails().getOrderNo();

        if (orderNo == null) {
            throw new IllegalArgumentException("Order number is required for payment");
        }

        OrderDetails order = orderRepository.findById(orderNo)
                .orElseThrow(() -> new OrderNotFoundException(orderNo));

        if (!order.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Order does not belong to this user");
        }

        return order;
    }

    private Double orderTotal(OrderDetails order) {
        Cart cart = order.getCart();

        if (cart == null || cart.getTotalAmount() == null) {
            return 0.0;
        }

        return cart.getTotalAmount();
    }
}
