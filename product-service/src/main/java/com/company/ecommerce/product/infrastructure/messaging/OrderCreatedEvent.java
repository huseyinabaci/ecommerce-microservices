package com.company.ecommerce.product.infrastructure.messaging;

public record OrderCreatedEvent(String orderId,String productId, int quantity) {
}
