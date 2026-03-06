package com.example.demo.product.application.command.service;

import com.example.demo.product.application.command.usecase.ProductCommandUseCase;
import com.example.demo.product.domain.repository.command.ProductCommandRepository;
import com.example.demo.product.domain.model.Product;
import com.example.demo.product.domain.repository.query.ProductQueryRepository;
import com.example.demo.product.presentation.dto.request.CreateProductRequest;
import com.example.demo.product.presentation.dto.request.UpdateProductRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductCommandService implements ProductCommandUseCase {

    private final ProductCommandRepository productCommandRepository;
    private final ProductQueryRepository productQueryRepository;

    @Override
    @Transactional
    public Product create(CreateProductRequest request, UUID actorId){
        Product product = Product.create(
                request.sellerId(),
                request.name(),
                request.description(),
                request.price(),
                request.stock(),
                request.status(),
                actorId
        );
        return productCommandRepository.save(product);
    }

    @Override
    @Transactional
    public Product update(UUID productId, UpdateProductRequest request, UUID actorId) {
        Product product = findByIdOrThrow(productId);
        product.update(
                request.name(),
                request.description(),
                request.price(),
                request.stock(),
                request.status(),
                actorId
        );
        return product;
    }

    @Override
    @Transactional
    public void delete(UUID productId) {
        Product product = findByIdOrThrow(productId);
        productCommandRepository.delete(product);
    }

    private Product findByIdOrThrow(UUID productId) {
        return productCommandRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }


    private UUID toUuid(String value, String sellerId) {
        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, sellerId + " must be valid UUID");
        }
    }
}
