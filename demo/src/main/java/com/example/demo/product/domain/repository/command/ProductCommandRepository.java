package com.example.demo.product.domain.repository.command;

import com.example.demo.product.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductCommandRepository {
    Product save(Product product);
    Optional<Product> findById(UUID productId);
    void delete(Product product);
}
