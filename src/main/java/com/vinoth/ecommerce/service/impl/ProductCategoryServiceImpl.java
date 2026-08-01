package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.ProductCategory;
import com.vinoth.ecommerce.exception.CategoryNotFoundException;
import com.vinoth.ecommerce.repository.ProductCategoryRepository;
import com.vinoth.ecommerce.service.ProductCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository categoryRepository;

    @Override
    public ProductCategory addCategory(ProductCategory category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Category already exists");
        }
        return categoryRepository.save(category);
    }

    @Override
    public ProductCategory getCategoryById(Long categoryId) {
        Optional<ProductCategory> category = categoryRepository.findById(categoryId);
        return category.orElseThrow(() -> new CategoryNotFoundException(categoryId));
    }

    @Override
    public ProductCategory updateCategory(Long categoryId, ProductCategory updatedCategory) {
        ProductCategory category = getCategoryById(categoryId);

        category.setName(updatedCategory.getName());

        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(categoryId);
        }

        categoryRepository.deleteById(categoryId);
    }
}
