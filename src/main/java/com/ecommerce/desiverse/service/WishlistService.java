package com.ecommerce.desiverse.service;

import com.ecommerce.desiverse.entity.Wishlist;
import com.ecommerce.desiverse.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository repo;

    public Wishlist add(Wishlist w) {

        if (repo.existsByUserIdAndProductId(
                w.getUserId(), w.getProductId())) {

            return w; // already exists
        }

        return repo.save(w);
    }

    public void remove(Long userId, Long productId) {
        repo.deleteByUserIdAndProductId(userId, productId);
    }

    public List<Wishlist> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}
