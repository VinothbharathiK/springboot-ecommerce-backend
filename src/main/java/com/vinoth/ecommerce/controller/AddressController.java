package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.entity.Address;
import com.vinoth.ecommerce.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userId}/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public Address addAddress(@PathVariable Long userId,
                              @RequestBody Address address) {
        return addressService.addAddress(userId, address);
    }

    @GetMapping
    public List<Address> getAllAddresses(@PathVariable Long userId) {
        return addressService.getAllAddresses(userId);
    }

    @GetMapping("/{addressId}")
    public Address getAddressById(@PathVariable Long userId,
                                  @PathVariable Long addressId) {
        return addressService.getAddressById(userId, addressId);
    }

    @PutMapping("/{addressId}")
    public Address updateAddress(@PathVariable Long userId,
                                 @PathVariable Long addressId,
                                 @RequestBody Address address) {
        return addressService.updateAddress(userId, addressId, address);
    }

    @DeleteMapping("/{addressId}")
    public void deleteAddress(@PathVariable Long userId,
                              @PathVariable Long addressId) {
        addressService.deleteAddress(userId, addressId);
    }
}
