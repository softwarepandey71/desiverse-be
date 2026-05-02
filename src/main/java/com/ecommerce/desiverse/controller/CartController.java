package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.CartItem;
import com.ecommerce.desiverse.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    @Autowired
    private CartService service;

    // ➕ ADD
    @PostMapping("/add")
    public CartItem add(@RequestParam Long userId,
                        @RequestParam Long productId) {
        return service.add(userId, productId);
    }

    // 📦 GET
    @GetMapping("/{userId}")
    public List<CartItem> get(@PathVariable Long userId) {
        return service.getCart(userId);
    }

    // 🔁 UPDATE QTY
    @PutMapping("/update")
    public CartItem update(@RequestParam Long userId,
                           @RequestParam Long productId,
                           @RequestParam int qty) {
        return service.updateQty(userId, productId, qty);
    }

    // ❌ REMOVE
    @DeleteMapping("/remove")
    public void remove(@RequestParam Long userId,
                       @RequestParam Long productId) {
        service.remove(userId, productId);
    }
}