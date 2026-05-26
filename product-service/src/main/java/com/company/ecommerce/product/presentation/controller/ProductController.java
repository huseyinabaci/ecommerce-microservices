package com.company.ecommerce.product.presentation.controller;

import com.company.ecommerce.product.application.dto.ProductCreateRequest;
import com.company.ecommerce.product.application.dto.ProductResponse;
import com.company.ecommerce.product.application.service.ProductUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductUseCase productUseCase;

    public ProductController(ProductUseCase productUseCase) {
        this.productUseCase = productUseCase;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductCreateRequest request){
        ProductResponse response = productUseCase.createProduct(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable String id){
        ProductResponse response = productUseCase.getProductById(id);
        return ResponseEntity.ok(response);
    }
}
