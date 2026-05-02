package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.Product;
import com.ecommerce.desiverse.entity.User;
import com.ecommerce.desiverse.repository.ProductRepository;
import com.ecommerce.desiverse.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;

    // ✅ Add product (Vendor/Admin)
    @PostMapping
    public Product add(@RequestBody Product product, Principal principal) {

        String email = principal.getName();  // JWT se user

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        product.setVendorId(user.getId());

        return productRepository.save(product);
    }

    // ✅ Get all approved products (Public)
    @GetMapping
    public List<Product> getApprovedProducts() {
        return productRepository.findByApprovedTrue();
    }

    // ✅ Vendor ka apna product
    @GetMapping("/my")
    public List<Product> myProducts(Authentication auth) {
        return productRepository.findByVendorEmail(auth.getName());
    }

    @PutMapping("/approve/{id}")
    public Product approve(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setApproved(true);
        return productRepository.save(product);
    }

    @GetMapping("/related")
    public List<Product> related(@RequestParam String category) {
        return productRepository.findByCategory(category);
    }

    @GetMapping("/vendor")
    public List<Product> getVendorProducts(Principal principal) {

        String email = principal.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return productRepository.findByVendorId(user.getId());
    }
}