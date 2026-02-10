package com.example.shopspring.service.impl;

import com.example.shopspring.model.Product;
import com.example.shopspring.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public void save(Product product, MultipartFile multipartFile) {

    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public List<Product> findAll() {
        return List.of();
    }

    @Override
    public List<Product> findAllByCategoryId(Integer id) {
        return List.of();
    }

    @Override
    public Optional<Product> findById(Integer id) {
        return Optional.empty();
    }
}
