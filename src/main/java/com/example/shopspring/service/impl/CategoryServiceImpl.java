package com.example.shopspring.service.impl;

import com.example.shopspring.model.Category;
import com.example.shopspring.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryService {
    @Override
    public List<Category> findAll() {
        return List.of();
    }

    @Override
    public void save(Category category) {

    }

    @Override
    public void deleteById(Integer id) {

    }
}
