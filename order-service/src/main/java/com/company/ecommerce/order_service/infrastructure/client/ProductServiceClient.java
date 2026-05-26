package com.company.ecommerce.order_service.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PRODUCT-SERVICE", fallback = ProductServiceFallback.class)
public interface ProductServiceClient {
    @GetMapping("/api/products/{id}")
    ProductDto getProductById(@PathVariable String id);
}
