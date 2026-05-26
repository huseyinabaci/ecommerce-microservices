package com.company.ecommerce.product.infrastructure.repository;

import com.company.ecommerce.product.domain.model.Product;
import com.company.ecommerce.product.domain.repository.ProductRepository;
import com.company.ecommerce.product.infrastructure.entity.ProductEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ProductRepositoryImpl implements ProductRepository {

    private final SpringDataProductRepository springDataProductRepository;

    public ProductRepositoryImpl(SpringDataProductRepository springDataProductRepository) {
        this.springDataProductRepository = springDataProductRepository;
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity =  new ProductEntity(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStockQuantity()
        );

        ProductEntity savedEntity = springDataProductRepository.save(entity);
        return new Product(savedEntity.getId(), savedEntity.getName(), savedEntity.getPrice(), savedEntity.getStockQuantity());
    }

    @Override
    public Optional<Product> findById(String id) {
        return springDataProductRepository.findById(id)
                .map((entity) -> new Product(entity.getId(), entity.getName(), entity.getPrice(), entity.getStockQuantity()));
    }
}
