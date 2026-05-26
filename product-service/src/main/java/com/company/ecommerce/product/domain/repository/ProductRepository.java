package com.company.ecommerce.product.domain.repository;

import com.company.ecommerce.product.domain.model.Product;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(String id);
}