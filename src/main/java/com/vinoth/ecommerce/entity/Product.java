package com.vinoth.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.query.Order;

import java.util.List;

@Entity
@Data
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String name;
    private Double price;
    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonBackReference("category-products")
    private ProductCategory productCategory;

    @ManyToMany(mappedBy = "products")
    @JsonIgnore
    private List<Cart> carts;

    @ManyToMany(mappedBy = "products")
    @JsonIgnore
    private List<OrderDetails> orderDetails;
}
