package com.vinoth.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AdminUserDetailsDto {

    private UserDto user;
    private List<AddressDto> addresses;
    private List<PaymentDto> payments;
    private CartDto cart;
    private List<OrderDetailsDto> orders;
}
