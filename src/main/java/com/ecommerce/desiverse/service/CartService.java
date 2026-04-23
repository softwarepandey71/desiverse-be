package com.ecommerce.desiverse.service;

import com.ecommerce.desiverse.entity.CartItem;
import com.ecommerce.desiverse.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository repo;

    public CartItem add(CartItem item) {
        return repo.save(item);
    }

    public List<CartItem> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}
