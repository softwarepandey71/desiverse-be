package com.ecommerce.desiverse.repository;

import com.ecommerce.desiverse.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByApprovedTrue();

    List<Product> findByVendorEmail(String email);
    List<Product> findTop5ByOrderByIdDesc();
    List<Product> findByCategory(String category);
    List<Product> findByVendorId(Long vendorId);

    long countByApprovedTrue();
    long countByApprovedFalse();

}