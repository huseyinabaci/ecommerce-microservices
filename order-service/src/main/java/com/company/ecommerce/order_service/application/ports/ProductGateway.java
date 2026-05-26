package com.company.ecommerce.order_service.application.ports;

import java.math.BigDecimal;

public interface ProductGateway {
    ProductData getProductById(String productId);

    record ProductData(String id, String name, BigDecimal price, int stockQuantity){}
}
