package com.vinoth.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderDetailsDto {

    private Long orderNo;
    private Long cartId;
    private Double orderAmount;
    private LocalDate orderDate;
    private List<Long> productIds;
    private Long paymentId;
    private Long trackingId;
}
