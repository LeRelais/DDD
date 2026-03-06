package com.example.demo.product.infrastructure.persistence.command;

import com.example.demo.product.domain.repository.command.ProductCommandRepository;
import com.example.demo.product.domain.model.Product;
import com.example.demo.product.infrastructure.persistence.ProductJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProductCommandRepositoryAdapter implements ProductCommandRepository {

    private final ProductJpaRepository productJpaRepository;

    public ProductCommandRepositoryAdapter(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }

    @Override
    public Product save(Product product) {
        return productJpaRepository.save(product);
    }

    @Override
    public Optional<Product> findById(UUID productId) {
        return productJpaRepository.findById(productId);
    }

    @Override
    public void delete(Product product) {
        productJpaRepository.delete(product);
    }
}
