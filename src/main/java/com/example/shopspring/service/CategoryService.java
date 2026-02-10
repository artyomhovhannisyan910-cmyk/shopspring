package com.example.shopspring.service;

import com.example.shopspring.model.Category;

import java.util.List;

public interface CategoryService {

    List<Category> findAll();

    void save(Category category);

    void deleteById(Integer id);
}
