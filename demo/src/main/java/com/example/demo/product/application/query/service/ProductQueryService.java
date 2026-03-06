package com.example.demo.product.application.query.service;

import com.example.demo.product.application.exception.ProductNotFoundException;
import com.example.demo.product.application.query.usecase.ProductQueryUseCase;
import com.example.demo.product.domain.model.Product;
import com.example.demo.product.domain.repository.query.ProductQueryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ProductQueryService implements ProductQueryUseCase {
    private final ProductQueryRepository productQueryRepository;

    public ProductQueryService(ProductQueryRepository productQueryRepository) {
        this.productQueryRepository = productQueryRepository;
    }

    @Override
    public Product getById(UUID productId) {
        return productQueryRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    @Override
    public List<Product> getAll() {
        return productQueryRepository.findAll();
    }
}
