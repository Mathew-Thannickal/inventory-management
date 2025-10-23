package com.example.inventory.repository;

import com.example.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // SQL Server pagination to safely parameterize limit
    @Query(value = "SELECT * FROM Products ORDER BY Stock DESC, ProductId ASC OFFSET 0 ROWS FETCH NEXT :limit ROWS ONLY", nativeQuery = true)
    List<Product> findTopProducts(@Param("limit") int limit);

    @Query(value = "SELECT COUNT(*) FROM Products", nativeQuery = true)
    long countAllProducts();
}
