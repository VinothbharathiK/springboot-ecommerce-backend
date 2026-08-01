package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.AddressDto;
import com.vinoth.ecommerce.dto.AdminUserDetailsDto;
import com.vinoth.ecommerce.dto.CartDto;
import com.vinoth.ecommerce.dto.OrderDetailsDto;
import com.vinoth.ecommerce.dto.PaymentDto;
import com.vinoth.ecommerce.dto.ProductCategoryDto;
import com.vinoth.ecommerce.dto.ProductDto;
import com.vinoth.ecommerce.dto.UserDto;
import com.vinoth.ecommerce.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public List<UserDto> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/users/{userId}")
    public AdminUserDetailsDto getUserDetails(@PathVariable Long userId) {
        return adminService.getUserDetails(userId);
    }

    @DeleteMapping("/users/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        adminService.deleteUser(userId);
        return "User deleted successfully";
    }

    @GetMapping("/products")
    public List<ProductDto> getAllProducts() {
        return adminService.getAllProducts();
    }

    @DeleteMapping("/products/{productId}")
    public String deleteProduct(@PathVariable Long productId) {
        adminService.deleteProduct(productId);
        return "Product deleted successfully";
    }

    @GetMapping("/categories")
    public List<ProductCategoryDto> getAllCategories() {
        return adminService.getAllCategories();
    }

    @DeleteMapping("/categories/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId) {
        adminService.deleteCategory(categoryId);
        return "Category deleted successfully";
    }

    @GetMapping("/orders")
    public List<OrderDetailsDto> getAllOrders() {
        return adminService.getAllOrders();
    }

    @GetMapping("/payments")
    public List<PaymentDto> getAllPayments() {
        return adminService.getAllPayments();
    }

    @GetMapping("/carts")
    public List<CartDto> getAllCarts() {
        return adminService.getAllCarts();
    }

    @GetMapping("/addresses")
    public List<AddressDto> getAllAddresses() {
        return adminService.getAllAddresses();
    }
}
