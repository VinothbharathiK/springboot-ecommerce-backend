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
                productIds(cart.getProducts()),
                cart.getTotalAmount()
        );
    }

    public static OrderDetailsDto toOrderDetailsDto(OrderDetails order) {
        if (order == null) {
            return null;
        }

        Long trackingId = order.getTrackingDetail() == null ? null : order.getTrackingDetail().getTrackingId();
        Long paymentId = order.getPayment() == null ? null : order.getPayment().getPaymentId();
        Cart cart = order.getCart();
        return new OrderDetailsDto(
                order.getOrderNo(),
                cart == null ? null : cart.getCartId(),
                cart == null ? null : cart.getTotalAmount(),
                order.getOrderDate(),
                cart == null ? List.of() : productIds(cart.getProducts()),
                paymentId,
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
                payment.getAmount(),
                payment.getPaymentDate(),
                payment.getOrderDetails() == null ? null : payment.getOrderDetails().getOrderNo()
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
