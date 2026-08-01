package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.Address;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.AddressNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.AddressRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import com.vinoth.ecommerce.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    @Override
    public Address addAddress(Long userId, Address address) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        address.setUser(user);

        return addressRepository.save(address);
    }

    @Override
    public List<Address> getAllAddresses(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return addressRepository.findByUserUserId(userId);
    }

    @Override
    public Address getAddressById(Long userId, Long addressId) {

        return addressRepository.findByAddressIdAndUserUserId(addressId, userId)
                .orElseThrow(() -> new AddressNotFoundException(addressId));
    }

    @Override
    public Address updateAddress(Long userId, Long addressId, Address updatedAddress) {

        Address existingAddress = addressRepository
                .findByAddressIdAndUserUserId(addressId, userId)
                .orElseThrow(() -> new AddressNotFoundException(addressId));

        existingAddress.setAddressLine(updatedAddress.getAddressLine());
        existingAddress.setCity(updatedAddress.getCity());
        existingAddress.setState(updatedAddress.getState());
        existingAddress.setCountry(updatedAddress.getCountry());

        return addressRepository.save(existingAddress);
    }

    @Override
    public void deleteAddress(Long userId, Long addressId) {

        Address address = addressRepository
                .findByAddressIdAndUserUserId(addressId, userId)
                .orElseThrow(() -> new AddressNotFoundException(addressId));

        addressRepository.delete(address);
    }
}
