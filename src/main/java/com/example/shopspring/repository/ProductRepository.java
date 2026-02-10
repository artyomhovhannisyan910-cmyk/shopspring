package com.example.shopspring.repository;

import com.example.shopspring.model.Category;
import com.example.shopspring.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByCategory(Category category);

    Optional<Product> findById(Category category, Integer id);
}
