package com.company.ecommerce.order_service.domain.repository;

import com.company.ecommerce.order_service.domain.model.Order;

public interface OrderRepository {
    Order save(Order order);
}
