package com.ecommerce.desiverse.service;

import com.ecommerce.desiverse.entity.Product;
import com.ecommerce.desiverse.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }

    public Product approveProduct(Long productId) {
        Product product = repo.findById(productId).orElseThrow();
        product.setApproved(true);
        return repo.save(product);
    }

    public List<Product> getApprovedProducts() {
        return repo.findByApprovedTrue();
    }
}