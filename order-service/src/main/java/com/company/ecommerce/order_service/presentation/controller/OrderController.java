package com.company.ecommerce.order_service.presentation.controller;

import com.company.ecommerce.order_service.application.dto.OrderCreateRequest;
import com.company.ecommerce.order_service.application.dto.OrderResponse;
import com.company.ecommerce.order_service.application.service.OrderUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderUseCase orderUseCase;

    public OrderController(OrderUseCase orderUseCase) {
        this.orderUseCase = orderUseCase;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderCreateRequest request){
        OrderResponse response = orderUseCase.createOrder(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
