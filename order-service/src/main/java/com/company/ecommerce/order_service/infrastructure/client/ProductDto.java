package com.company.ecommerce.order_service.infrastructure.client;

import java.math.BigDecimal;

public record ProductDto(String id, String name, BigDecimal price, int stockQuantity) {
}
