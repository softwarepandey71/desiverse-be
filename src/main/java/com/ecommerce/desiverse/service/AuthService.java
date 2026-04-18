package com.ecommerce.desiverse.service;

import com.ecommerce.desiverse.entity.User;
import com.ecommerce.desiverse.repository.UserRepository;
import com.ecommerce.desiverse.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;

    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        return repo.save(user);
    }
}
