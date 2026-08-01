package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.ProductCategoryDto;
import com.vinoth.ecommerce.entity.ProductCategory;
import com.vinoth.ecommerce.service.ProductCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final ProductCategoryService categoryService;

    @PostMapping
    public ProductCategoryDto addCategory(@RequestBody ProductCategory category) {
        return DtoMapper.toProductCategoryDto(categoryService.addCategory(category));
    }

    @GetMapping("/{categoryId}")
    public ProductCategoryDto getCategoryById(@PathVariable Long categoryId) {
        return DtoMapper.toProductCategoryDto(categoryService.getCategoryById(categoryId));
    }

    @PutMapping("/{categoryId}")
    public ProductCategoryDto updateCategory(@PathVariable Long categoryId,
                                             @RequestBody ProductCategory category) {
        return DtoMapper.toProductCategoryDto(categoryService.updateCategory(categoryId, category));
    }

    @DeleteMapping("/{categoryId}")
    public void deleteCategory(@PathVariable Long categoryId) {
        categoryService.deleteCategory(categoryId);
    }
}
