package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.dto.AddressDto;
import com.vinoth.ecommerce.dto.AdminUserDetailsDto;
import com.vinoth.ecommerce.dto.CartDto;
import com.vinoth.ecommerce.dto.OrderDetailsDto;
import com.vinoth.ecommerce.dto.PaymentDto;
import com.vinoth.ecommerce.dto.ProductCategoryDto;
import com.vinoth.ecommerce.dto.ProductDto;
import com.vinoth.ecommerce.dto.UserDto;
import com.vinoth.ecommerce.entity.TrackingDetail;

import java.util.List;

public interface AdminService {

    List<UserDto> getAllUsers();

    AdminUserDetailsDto getUserDetails(Long userId);

    void deleteUser(Long userId);

    List<ProductDto> getAllProducts();

    void deleteProduct(Long productId);

    List<ProductCategoryDto> getAllCategories();

    void deleteCategory(Long categoryId);

    List<OrderDetailsDto> getAllOrders();

    TrackingDetail addTrackingDetail(Long orderId, TrackingDetail trackingDetail);

    TrackingDetail updateTrackingDetail(Long orderId, TrackingDetail trackingDetail);

    void deleteTrackingDetail(Long orderId);

    List<PaymentDto> getAllPayments();

    List<CartDto> getAllCarts();

    List<AddressDto> getAllAddresses();
}
