package com.company.ecommerce.order_service.application.dto;

import com.company.ecommerce.order_service.domain.model.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(String id, String productId, int quantity, BigDecimal totalPrice, LocalDateTime orderDate, String status) {
    public static OrderResponse fromDomain(Order order){
        return new OrderResponse(
                order.getId(), order.getProductId(), order.getQuantity(), order.getTotalPrice(), order.getOrderDate(), order.getStatus()
        );
    }
}
