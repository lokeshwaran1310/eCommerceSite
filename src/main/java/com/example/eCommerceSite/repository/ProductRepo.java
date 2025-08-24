package com.example.eCommerceSite.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eCommerceSite.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByNameContaining(String name);
}