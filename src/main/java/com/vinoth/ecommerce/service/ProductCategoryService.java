package com.vinoth.ecommerce.service;

import java.util.Optional;

import com.vinoth.ecommerce.exception.CategoryNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.vinoth.ecommerce.entity.ProductCategory;
import com.vinoth.ecommerce.repository.ProductCategoryRepository;

@Service
@RequiredArgsConstructor
public class ProductCategoryService {

    private final ProductCategoryRepository categoryRepository;


    public ProductCategory addCategory(ProductCategory category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Category already exists");
        }
        return categoryRepository.save(category);
    }

    public ProductCategory getCategoryById(Long categoryId) {
        Optional<ProductCategory> category = categoryRepository.findById(categoryId);
        return category.orElseThrow(() -> new CategoryNotFoundException(categoryId));
    }

    public ProductCategory updateCategory(Long categoryId, ProductCategory updatedCategory) {
        ProductCategory category = getCategoryById(categoryId);

        category.setName(updatedCategory.getName());

        return categoryRepository.save(category);
    }

    public void deleteCategory(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(categoryId);
        }

        categoryRepository.deleteById(categoryId);
    }
}
