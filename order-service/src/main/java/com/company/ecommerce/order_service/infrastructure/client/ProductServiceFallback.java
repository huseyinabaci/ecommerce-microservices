package com.company.ecommerce.order_service.infrastructure.client;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProductServiceFallback implements ProductServiceClient {
    @Override
    public ProductDto getProductById(String id) {
        System.out.println("Product Service'e ulaşılamıyor! Circuit Breaker devreye girdi.");
        return new ProductDto("id","Bilinmeyen Ürün (Service Kapalı)", BigDecimal.ZERO, 0);
    }
}
