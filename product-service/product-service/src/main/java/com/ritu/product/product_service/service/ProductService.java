package com.ritu.product.product_service.service;


import org.springframework.stereotype.Service;

import com.ritu.product.product_service.model.Product;

import java.util.List;

@Service
public class ProductService {

    public List<Product> getProducts() {

        return List.of(
                new Product(1L, "Laptop", 70000),
                new Product(2L, "Mobile", 30000),
                new Product(3L, "Keyboard", 2000)
        );
    }

    public Product getProductById(Long id) {

        return getProducts()
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}