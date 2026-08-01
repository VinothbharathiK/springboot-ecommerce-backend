package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.AddressDto;
import com.vinoth.ecommerce.dto.DtoMapper;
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
    public AddressDto addAddress(@PathVariable Long userId,
                                 @RequestBody Address address) {
        return DtoMapper.toAddressDto(addressService.addAddress(userId, address));
    }

    @GetMapping
    public List<AddressDto> getAllAddresses(@PathVariable Long userId) {
        return addressService.getAllAddresses(userId)
                .stream()
                .map(DtoMapper::toAddressDto)
                .toList();
    }

    @GetMapping("/{addressId}")
    public AddressDto getAddressById(@PathVariable Long userId,
                                     @PathVariable Long addressId) {
        return DtoMapper.toAddressDto(addressService.getAddressById(userId, addressId));
    }

    @PutMapping("/{addressId}")
    public AddressDto updateAddress(@PathVariable Long userId,
                                    @PathVariable Long addressId,
                                    @RequestBody Address address) {
        return DtoMapper.toAddressDto(addressService.updateAddress(userId, addressId, address));
    }

    @DeleteMapping("/{addressId}")
    public String deleteAddress(@PathVariable Long userId,
                              @PathVariable Long addressId) {
        addressService.deleteAddress(userId, addressId);
        return "Address deleted successfully";
    }
}
