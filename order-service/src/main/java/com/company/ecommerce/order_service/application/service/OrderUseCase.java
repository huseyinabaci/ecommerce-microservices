package com.company.ecommerce.order_service.application.service;

import com.company.ecommerce.order_service.application.dto.OrderCreateRequest;
import com.company.ecommerce.order_service.application.dto.OrderResponse;

public interface OrderUseCase {
    OrderResponse createOrder(OrderCreateRequest command);
}
