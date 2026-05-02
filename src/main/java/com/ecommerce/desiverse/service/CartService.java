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

    // ➕ ADD TO CART
    public CartItem add(Long userId, Long productId) {

        CartItem item = repo.findByUserIdAndProductId(userId, productId)
                .orElse(null);

        if (item != null) {
            item.setQuantity(item.getQuantity() + 1);
        } else {
            item = new CartItem();
            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1);
        }

        return repo.save(item);
    }

    // 📦 GET CART
    public List<CartItem> getCart(Long userId) {
        return repo.findByUserId(userId);
    }

    // ➖ UPDATE QTY
    public CartItem updateQty(Long userId, Long productId, int qty) {

        CartItem item = repo.findByUserIdAndProductId(userId, productId)
                .orElseThrow();

        item.setQuantity(qty);
        return repo.save(item);
    }

    // ❌ REMOVE
    public void remove(Long userId, Long productId) {
        repo.deleteByUserIdAndProductId(userId, productId);
    }
}
