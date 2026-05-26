package com.company.ecommerce.product.application.dto;

import com.company.ecommerce.product.domain.model.Product;

import java.math.BigDecimal;

public record ProductResponse(String id, String name, BigDecimal price, int stockQuantity) {
    public static ProductResponse fromDomain(Product product){
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStockQuantity()
        );
    }
}
