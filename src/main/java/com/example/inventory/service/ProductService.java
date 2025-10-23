package com.example.inventory.service;

import com.example.inventory.model.ProductEntity;
import com.example.inventory.repository.ProductRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductEntity> listProducts() throws DataAccessException {
        return productRepository.findAll();
    }
}
