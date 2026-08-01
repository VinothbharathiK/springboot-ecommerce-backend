package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.Product;

public interface ProductService {

    Product addProduct(Product product);

    Product getProductById(Long productId);

    Product updateProduct(Long productId, Product updatedProduct);

    void deleteProduct(Long productId);
}
