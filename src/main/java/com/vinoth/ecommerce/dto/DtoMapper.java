package com.vinoth.ecommerce.dto;

import com.vinoth.ecommerce.entity.Address;
import com.vinoth.ecommerce.entity.Cart;
import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.Payment;
import com.vinoth.ecommerce.entity.Product;
import com.vinoth.ecommerce.entity.ProductCategory;
import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.entity.User;

import java.util.List;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static AddressDto toAddressDto(Address address) {
        if (address == null) {
            return null;
        }

        return new AddressDto(
                address.getAddressId(),
                address.getAddressLine(),
                address.getCity(),
                address.getState(),
                address.getCountry()
        );
    }

    public static CartDto toCartDto(Cart cart) {
        if (cart == null) {
            return null;
        }

        Long userId = cart.getUser() == null ? null : cart.getUser().getUserId();
        return new CartDto(
                cart.getCartId(),
                userId,
                productIds(cart.getProducts())
        );
    }

    public static OrderDetailsDto toOrderDetailsDto(OrderDetails order) {
        if (order == null) {
            return null;
        }

        Long trackingId = order.getTrackingDetail() == null ? null : order.getTrackingDetail().getTrackingId();
        return new OrderDetailsDto(
                order.getOrderNo(),
                order.getOrderAmount(),
                order.getOrderDate(),
                productIds(order.getProducts()),
                trackingId
        );
    }

    public static PaymentDto toPaymentDto(Payment payment) {
        if (payment == null) {
            return null;
        }

        return new PaymentDto(
                payment.getPaymentId(),
                payment.getMethod(),
                payment.getAmount()
        );
    }

    public static ProductCategoryDto toProductCategoryDto(ProductCategory category) {
        if (category == null) {
            return null;
        }

        return new ProductCategoryDto(
                category.getCategoryId(),
                category.getName()
        );
    }

    public static ProductDto toProductDto(Product product) {
        if (product == null) {
            return null;
        }

        Long categoryId = product.getProductCategory() == null
                ? null
                : product.getProductCategory().getCategoryId();
        return new ProductDto(
                product.getProductId(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                categoryId
        );
    }

    public static TrackingDetailDto toTrackingDetailDto(TrackingDetail trackingDetail) {
        if (trackingDetail == null) {
            return null;
        }

        return new TrackingDetailDto(
                trackingDetail.getTrackingId(),
                trackingDetail.getStatus()
        );
    }

    public static UserDto toUserDto(User user) {
        if (user == null) {
            return null;
        }

        return new UserDto(
                user.getUserId(),
                user.getName(),
                user.getEmail()
        );
    }

    private static List<Long> productIds(List<Product> products) {
        if (products == null) {
            return List.of();
        }

        return products.stream()
                .map(Product::getProductId)
                .toList();
    }
}
