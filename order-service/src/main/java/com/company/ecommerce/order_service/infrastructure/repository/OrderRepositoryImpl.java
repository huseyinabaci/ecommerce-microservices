package com.company.ecommerce.order_service.infrastructure.repository;

import com.company.ecommerce.order_service.domain.model.Order;
import com.company.ecommerce.order_service.domain.repository.OrderRepository;
import com.company.ecommerce.order_service.infrastructure.entity.OrderEntity;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final SpringDataOrderRepository springDataOrderRepository;

    public OrderRepositoryImpl(SpringDataOrderRepository springDataOrderRepository) {
        this.springDataOrderRepository = springDataOrderRepository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity entity = new OrderEntity(
                order.getId(),
                order.getProductId(),
                order.getQuantity(),
                order.getTotalPrice(),
                order.getOrderDate(),
                order.getStatus()
        );
        OrderEntity savedEntity = springDataOrderRepository.save(entity);
        return new Order(
                savedEntity.getId(),
                savedEntity.getProductId(),
                savedEntity.getQuantity(),
                savedEntity.getTotalPrice(),
                savedEntity.getOrderDate(),
                savedEntity.getStatus()
        );
    }
}
