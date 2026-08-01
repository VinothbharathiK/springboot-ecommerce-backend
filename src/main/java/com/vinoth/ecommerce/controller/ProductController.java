package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.ProductDto;
import com.vinoth.ecommerce.entity.Product;
import com.vinoth.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductDto addProduct(@RequestBody Product product) {
        System.out.println(product.getProductCategory());
        System.out.println(product);
        return DtoMapper.toProductDto(productService.addProduct(product));
    }

    @GetMapping("/{productId}")
    public ProductDto getProductById(@PathVariable Long productId) {
        return DtoMapper.toProductDto(productService.getProductById(productId));
    }

    @PutMapping("/{productId}")
    public ProductDto updateProduct(@PathVariable Long productId,
                                    @RequestBody Product product) {
        return DtoMapper.toProductDto(productService.updateProduct(productId, product));
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return "Product deleted Succesfully";
    }
}
