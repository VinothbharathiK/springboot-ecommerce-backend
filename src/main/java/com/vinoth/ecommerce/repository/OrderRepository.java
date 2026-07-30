package com.vinoth.ecommerce.repository;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrderDetails, Long> {

    List<OrderDetails> findByUser(User user);

    List<OrderDetails> findByOrderDate(LocalDate orderDate);

    List<OrderDetails> findByOrderAmountGreaterThan(Double amount);

    List<OrderDetails> findByOrderAmountBetween(Double min, Double max);

    List<OrderDetails> findByUserUserId(Long userId);
}
