package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.Product;
import com.ecommerce.desiverse.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    // ✅ Add product (Vendor/Admin)
    @PostMapping
    public Product addProduct(@RequestBody Product product, Authentication auth) {

        String email = auth.getName();

        product.setVendorEmail(email);
        product.setApproved(false); // admin approve karega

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
}