package com.example.shopspring.service.impl;

import com.example.shopspring.model.User;
import com.example.shopspring.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public void save(User user) {

    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }
}
