package com.example.demo.product.application.command.usecase;

import com.example.demo.product.domain.model.Product;
import com.example.demo.product.presentation.dto.request.CreateProductRequest;
import com.example.demo.product.presentation.dto.request.UpdateProductRequest;

import java.util.List;
import java.util.UUID;

public interface ProductCommandUseCase {
    Product create(CreateProductRequest request, UUID actorId);

    Product update(UUID productId, UpdateProductRequest request, UUID actorId);

    void delete(UUID productId);
}
