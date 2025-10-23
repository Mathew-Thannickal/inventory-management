package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getTopProducts(int limit) {
        if (limit <= 0) {
            limit = 10;
        }
        return productRepository.findTopProducts(limit);
    }

    public long getCount() {
        return productRepository.countAllProducts();
    }
}
