package com.company.ecommerce.product.application.service;

import com.company.ecommerce.product.application.dto.ProductCreateRequest;
import com.company.ecommerce.product.application.dto.ProductResponse;

public interface ProductUseCase {
    ProductResponse createProduct(ProductCreateRequest request);
    ProductResponse getProductById(String id);
    void decreaseStock(String productId, int quantity);
}
