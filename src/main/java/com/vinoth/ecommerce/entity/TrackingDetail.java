package com.vinoth.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
public class TrackingDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trackingId;
    private String status;

    @OneToOne
    @JoinColumn(name = "order_details_id")
    @JsonIgnore
    private OrderDetails orderDetails;
}
