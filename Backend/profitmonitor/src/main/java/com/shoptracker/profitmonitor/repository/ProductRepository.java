package com.shoptracker.profitmonitor.repository;

import com.shoptracker.profitmonitor.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Search products whose name contains the given string (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);
}
