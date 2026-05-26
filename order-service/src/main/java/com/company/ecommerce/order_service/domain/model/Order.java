package com.company.ecommerce.order_service.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Order {
    private String id;
    private String productId;
    private int quantity;
    private BigDecimal totalPrice;
    private LocalDateTime orderDate;
    private String status;

    public Order(String id, String productId, int quantity, BigDecimal totalPrice, LocalDateTime orderDate, String status) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
        this.status = status;
    }

    public static Order createNew(String productId, int quantity, BigDecimal productPrice){
        if(quantity <= 0){
            throw new IllegalArgumentException("Miktar sıfırdan büyük olmalıdır.");}
            return new Order(
                    UUID.randomUUID().toString(),
                    productId,
                    quantity,
                    productPrice.multiply(BigDecimal.valueOf(quantity)),
                    LocalDateTime.now(),
                    "CREATED"
            );
    }

    public String getId(){return id;}
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
}
