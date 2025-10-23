package com.example.inventory.controller;

import com.example.inventory.model.Product;
import com.example.inventory.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
    private final ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/top")
    public List<Product> topProducts(@RequestParam(defaultValue = "10") int limit) {
        return productService.getTopProducts(limit);
    }

    @GetMapping("/count")
    public Map<String, Long> countProducts() {
        return Map.of("count", productService.getCount());
    }
}
