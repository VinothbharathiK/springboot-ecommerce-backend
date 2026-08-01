package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.ProductCategory;

public interface ProductCategoryService {

    ProductCategory addCategory(ProductCategory category);

    ProductCategory getCategoryById(Long categoryId);

    ProductCategory updateCategory(Long categoryId, ProductCategory updatedCategory);

    void deleteCategory(Long categoryId);
}
