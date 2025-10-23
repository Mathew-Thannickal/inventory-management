package com.example.inventory.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.inventory.service.ProductService;
import com.example.inventory.model.ProductEntity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class InventoryWebController {
    private final ProductService productService;

    public InventoryWebController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("pageTitle", "Products");
        List<ProductEntity> products;
        boolean dbDown = false;
        try {
            products = productService.listProducts();
        } catch (Exception ex) {
            dbDown = true;
            products = fallbackProducts();
        }
        model.addAttribute("products", products);
        model.addAttribute("dbDown", dbDown);
        return "products";
    }

    private List<ProductEntity> fallbackProducts() {
        List<ProductEntity> list = new ArrayList<>();
        list.add(new ProductEntity(null, "SKU-001", "Sample Product A", new BigDecimal("19.99"), 25));
        list.add(new ProductEntity(null, "SKU-002", "Sample Product B", new BigDecimal("9.49"), 12));
        list.add(new ProductEntity(null, "SKU-003", "Sample Product C", new BigDecimal("5.00"), 0));
        return list;
    }
}
