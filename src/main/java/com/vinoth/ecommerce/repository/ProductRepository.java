package com.vinoth.ecommerce.repository;

import com.vinoth.ecommerce.entity.Product;
import com.vinoth.ecommerce.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByProductCategory(ProductCategory category);

    List<Product> findByNameContaining(String keyword);

    List<Product> findByPriceBetween(Double min, Double max);

    List<Product> findByPriceLessThan(Double price);

    List<Product> findByPriceGreaterThan(Double price);

    List<Product> findByName(String name);
}