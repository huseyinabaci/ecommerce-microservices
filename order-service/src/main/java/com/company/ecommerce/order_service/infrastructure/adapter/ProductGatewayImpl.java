package com.company.ecommerce.order_service.infrastructure.adapter;

import com.company.ecommerce.order_service.application.ports.ProductGateway;
import com.company.ecommerce.order_service.infrastructure.client.ProductDto;
import com.company.ecommerce.order_service.infrastructure.client.ProductServiceClient;
import org.springframework.stereotype.Component;

@Component
public class ProductGatewayImpl implements ProductGateway {

    private final ProductServiceClient productServiceClient;

    public ProductGatewayImpl(ProductServiceClient productServiceClient) {
        this.productServiceClient = productServiceClient;
    }

    @Override
    public ProductData getProductById(String productId) {
        ProductDto dto = productServiceClient.getProductById(productId);
        return new ProductData(dto.id(), dto.name(), dto.price(), dto.stockQuantity());
    }
}
