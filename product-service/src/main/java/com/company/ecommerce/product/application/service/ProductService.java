package com.company.ecommerce.product.application.service;

import com.company.ecommerce.product.application.dto.ProductCreateRequest;
import com.company.ecommerce.product.application.dto.ProductResponse;
import com.company.ecommerce.product.domain.model.Product;
import com.company.ecommerce.product.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements ProductUseCase{

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse createProduct(ProductCreateRequest request) {
        Product product =  new Product(null, request.name(), request.price(), request.stockQuantity());
        Product saveProduct = productRepository.save(product);
        return ProductResponse.fromDomain(saveProduct);
    }

    @Override
    public ProductResponse getProductById(String id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı"));
        return ProductResponse.fromDomain(product);
    }

    @Override
    public void decreaseStock(String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Ürün Bulunamadı"));

        product.decreaseStock(quantity);
        productRepository.save(product);
    }
}
