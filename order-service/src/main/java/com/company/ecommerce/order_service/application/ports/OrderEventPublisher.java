package com.company.ecommerce.order_service.application.ports;

import com.company.ecommerce.order_service.domain.event.OrderCreatedEvent;

public interface OrderEventPublisher {
    void publishOrderCreatedEvent(OrderCreatedEvent event);
}
