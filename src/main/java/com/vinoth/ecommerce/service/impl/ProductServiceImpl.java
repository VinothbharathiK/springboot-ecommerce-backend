package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.Product;
import com.vinoth.ecommerce.entity.ProductCategory;
import com.vinoth.ecommerce.exception.CategoryNotFoundException;
import com.vinoth.ecommerce.exception.ProductNotFoundException;
import com.vinoth.ecommerce.repository.ProductCategoryRepository;
import com.vinoth.ecommerce.repository.ProductRepository;
import com.vinoth.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;

    @Override
    public Product addProduct(Product product) {

        Long categoryId = product.getProductCategory().getCategoryId();

        ProductCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(categoryId));

        product.setProductCategory(category);

        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    @Override
    public Product updateProduct(Long productId, Product updatedProduct) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());
        product.setDescription(updatedProduct.getDescription());

        if (updatedProduct.getProductCategory() != null) {
            Long categoryId = updatedProduct.getProductCategory().getCategoryId();

            ProductCategory category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new CategoryNotFoundException(categoryId));

            product.setProductCategory(category);
        }

        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long productId) {

        if (!productRepository.existsById(productId)) {
            throw new ProductNotFoundException(productId);
        }

        productRepository.deleteById(productId);
    }
}
