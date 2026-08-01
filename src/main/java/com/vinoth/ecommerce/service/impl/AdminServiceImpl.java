package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.dto.AddressDto;
import com.vinoth.ecommerce.dto.AdminUserDetailsDto;
import com.vinoth.ecommerce.dto.CartDto;
import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.OrderDetailsDto;
import com.vinoth.ecommerce.dto.PaymentDto;
import com.vinoth.ecommerce.dto.ProductCategoryDto;
import com.vinoth.ecommerce.dto.ProductDto;
import com.vinoth.ecommerce.dto.UserDto;
import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.CategoryNotFoundException;
import com.vinoth.ecommerce.exception.ProductNotFoundException;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.AddressRepository;
import com.vinoth.ecommerce.repository.CartRepository;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.PaymentRepository;
import com.vinoth.ecommerce.repository.ProductCategoryRepository;
import com.vinoth.ecommerce.repository.ProductRepository;
import com.vinoth.ecommerce.repository.UserRepository;
import com.vinoth.ecommerce.service.AdminService;
import com.vinoth.ecommerce.service.TrackingDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;
    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final CartRepository cartRepository;
    private final AddressRepository addressRepository;
    private final TrackingDetailService trackingDetailService;

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(DtoMapper::toUserDto)
                .toList();
    }

    @Override
    public AdminUserDetailsDto getUserDetails(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        List<AddressDto> addresses = addressRepository.findByUserUserId(userId)
                .stream()
                .map(DtoMapper::toAddressDto)
                .toList();

        List<PaymentDto> payments = paymentRepository.findByUserUserId(userId)
                .stream()
                .map(DtoMapper::toPaymentDto)
                .toList();

        List<OrderDetailsDto> orders = orderRepository.findByUserUserId(userId)
                .stream()
                .map(DtoMapper::toOrderDetailsDto)
                .toList();

        CartDto cart = cartRepository.findByUser(user)
                .map(DtoMapper::toCartDto)
                .orElse(null);

        return new AdminUserDetailsDto(
                DtoMapper.toUserDto(user),
                addresses,
                payments,
                cart,
                orders
        );
    }

    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }

        userRepository.deleteById(userId);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(DtoMapper::toProductDto)
                .toList();
    }

    @Override
    public void deleteProduct(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ProductNotFoundException(productId);
        }

        productRepository.deleteById(productId);
    }

    @Override
    public List<ProductCategoryDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(DtoMapper::toProductCategoryDto)
                .toList();
    }

    @Override
    public void deleteCategory(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(categoryId);
        }

        categoryRepository.deleteById(categoryId);
    }

    @Override
    public List<OrderDetailsDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(DtoMapper::toOrderDetailsDto)
                .toList();
    }

    @Override
    public TrackingDetail addTrackingDetail(Long orderId, TrackingDetail trackingDetail) {
        return trackingDetailService.addTrackingDetail(orderId, trackingDetail);
    }

    @Override
    public TrackingDetail updateTrackingDetail(Long orderId, TrackingDetail trackingDetail) {
        return trackingDetailService.updateTrackingDetail(orderId, trackingDetail);
    }

    @Override
    public void deleteTrackingDetail(Long orderId) {
        trackingDetailService.deleteTrackingDetail(orderId);
    }

    @Override
    public List<PaymentDto> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(DtoMapper::toPaymentDto)
                .toList();
    }

    @Override
    public List<CartDto> getAllCarts() {
        return cartRepository.findAll()
                .stream()
                .map(DtoMapper::toCartDto)
                .toList();
    }

    @Override
    public List<AddressDto> getAllAddresses() {
        return addressRepository.findAll()
                .stream()
                .map(DtoMapper::toAddressDto)
                .toList();
    }
}
