package com.company.ecommerce.product.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Product {
    private String id;
    private String name;
    private BigDecimal price;
    private  int stockQuantity;

    public Product(String id, String name, BigDecimal price, int stockQuantity) {
        // Kurallar burada uygulanır (Örn: Fiyat negatif olamaz)
        if(price  == null || price.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Fiyat sıfırdan küçük olamaz");
        }

        this.id = id == null ? UUID.randomUUID().toString() : id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void decreaseStock(int quantity)
    {
        if(this.stockQuantity < quantity){
            throw new IllegalArgumentException("Yetersiz stok!");
        }

        this.stockQuantity -= quantity;
    }

    public String getId()  { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
}
