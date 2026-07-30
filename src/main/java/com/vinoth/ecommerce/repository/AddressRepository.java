package com.vinoth.ecommerce.repository;

import com.vinoth.ecommerce.entity.Address;
import com.vinoth.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByUser(User user);

    List<Address> findByUserUserId(Long userId);

    Optional<Address> findByAddressIdAndUserUserId(Long addressId, Long userId);

    List<Address> findByCity(String city);

    List<Address> findByState(String state);

    List<Address> findByCountry(String country);
}