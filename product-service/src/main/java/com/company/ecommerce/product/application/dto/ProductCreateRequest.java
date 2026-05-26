package com.company.ecommerce.product.application.dto;

import java.math.BigDecimal;

public record ProductCreateRequest(String name, BigDecimal price, int stockQuantity){

}