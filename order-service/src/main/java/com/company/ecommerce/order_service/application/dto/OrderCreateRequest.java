package com.company.ecommerce.order_service.application.dto;

public record OrderCreateRequest(String productId, int quantity) {
}
