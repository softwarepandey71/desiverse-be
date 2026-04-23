package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.Wishlist;
import com.ecommerce.desiverse.repository.WishlistRepository;
import com.ecommerce.desiverse.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin
public class WishlistController {

    @Autowired
    private WishlistService service;

    // ➕ Add to wishlist
    @PostMapping
    public Wishlist add(@RequestBody Wishlist w) {
        return service.add(w);
    }

    // 📦 Get wishlist
    @GetMapping("/{userId}")
    public List<Wishlist> get(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    // ❌ Remove item
    @DeleteMapping("/remove")
    public void remove(@RequestParam Long userId,
                       @RequestParam Long productId) {
        service.remove(userId, productId);
    }
}
