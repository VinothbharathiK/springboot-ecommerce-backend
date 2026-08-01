package com.vinoth.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class OrderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderNo;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    private LocalDate orderDate;

    @OneToOne(mappedBy = "orderDetails")
    private Payment payment;

    @OneToOne(mappedBy = "orderDetails")
    private TrackingDetail trackingDetail;
}
