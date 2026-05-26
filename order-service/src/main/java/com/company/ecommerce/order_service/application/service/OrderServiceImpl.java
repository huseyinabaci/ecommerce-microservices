package com.company.ecommerce.order_service.application.service;

import com.company.ecommerce.order_service.application.dto.OrderCreateRequest;
import com.company.ecommerce.order_service.application.dto.OrderResponse;
import com.company.ecommerce.order_service.application.ports.OrderEventPublisher;
import com.company.ecommerce.order_service.application.ports.ProductGateway;
import com.company.ecommerce.order_service.domain.event.OrderCreatedEvent;
import com.company.ecommerce.order_service.domain.model.Order;
import com.company.ecommerce.order_service.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderUseCase {

    private final OrderRepository orderRepository;
    private final ProductGateway productGateway;
    private final OrderEventPublisher orderEventPublisher;

    public OrderServiceImpl(OrderRepository orderRepository, ProductGateway productGateway, OrderEventPublisher orderEventPublisher) {
        this.orderRepository = orderRepository;
        this.productGateway = productGateway;
        this.orderEventPublisher = orderEventPublisher;
    }

    @Override
    public OrderResponse createOrder(OrderCreateRequest request) {

        ProductGateway.ProductData product = productGateway.getProductById(request.productId());

        if(product.stockQuantity() < request.quantity()){
            throw new RuntimeException("Yetersiz Stok !");
        }

        Order order = Order.createNew(request.productId(), request.quantity(), product.price());
        Order saveOrder = orderRepository.save(order);

        orderEventPublisher.publishOrderCreatedEvent(new OrderCreatedEvent(saveOrder.getId(), saveOrder.getProductId(), saveOrder.getQuantity()));

        return OrderResponse.fromDomain(saveOrder);
    }
}
