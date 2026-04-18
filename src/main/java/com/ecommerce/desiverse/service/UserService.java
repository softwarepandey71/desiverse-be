package com.ecommerce.desiverse.service;

import com.ecommerce.desiverse.entity.User;
import com.ecommerce.desiverse.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User save(User user) {
        return repo.save(user);
    }
}
