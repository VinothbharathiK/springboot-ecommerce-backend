package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Address;

import java.util.List;

public interface AddressService {

    Address addAddress(Long userId, Address address);

    List<Address> getAllAddresses(Long userId);

    Address getAddressById(Long userId, Long addressId);

    Address updateAddress(Long userId, Long addressId, Address updatedAddress);

    void deleteAddress(Long userId, Long addressId);
}
