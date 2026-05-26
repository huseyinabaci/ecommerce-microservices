package com.company.ecommerce.order_service.domain.event;

public record OrderCreatedEvent(String orderId, String productId, int quantity) {
}
