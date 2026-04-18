package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.Order;
import com.ecommerce.desiverse.entity.Product;
import com.ecommerce.desiverse.entity.User;
import com.ecommerce.desiverse.repository.ProductRepository;
import com.ecommerce.desiverse.repository.UserRepository;
import com.ecommerce.desiverse.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ProductService service;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;



    @PutMapping("/product/{id}/approve")
    public Product approve(@PathVariable Long id) {
        return service.approveProduct(id);
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats() {

        long totalUsers = userRepo.count();
        long totalProducts = productRepo.count();
        long approved = productRepo.countByApprovedTrue();
        long pending = productRepo.countByApprovedFalse();

        Map<String, Object> stats = new HashMap<>();
        stats.put("users", totalUsers);
        stats.put("products", totalProducts);
        stats.put("approved", approved);
        stats.put("pending", pending);

        return stats;
    }

    @GetMapping("/recent-products")
    public List<Product> recentProducts() {
        return productRepo.findTop5ByOrderByIdDesc();
    }

    @GetMapping("/recent-users")
    public List<User> recentUsers() {
        return userRepo.findTop5ByOrderByIdDesc();
    }



}
