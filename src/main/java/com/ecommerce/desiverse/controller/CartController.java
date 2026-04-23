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

    @PostMapping
    public CartItem add(@RequestBody CartItem item) {
        return service.add(item);
    }

    @GetMapping("/{userId}")
    public List<CartItem> get(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
}
