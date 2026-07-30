package com.vinoth.ecommerce.repository;

import com.vinoth.ecommerce.entity.Payment;
import com.vinoth.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByUser(User user);

    List<Payment> findByMethod(String method);

    List<Payment> findByAmountGreaterThan(Double amount);

    List<Payment> findByUserUserId(Long userId);
}