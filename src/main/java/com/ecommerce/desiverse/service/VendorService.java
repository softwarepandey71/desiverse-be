package com.ecommerce.desiverse.service;

import com.ecommerce.desiverse.entity.User;
import com.ecommerce.desiverse.entity.Vendor;
import com.ecommerce.desiverse.repository.UserRepository;
import com.ecommerce.desiverse.repository.VendorRepository;
import org.springframework.stereotype.Service;

@Service
public class VendorService {

    private final VendorRepository vendorRepo;
    private final UserRepository userRepo;

    public VendorService(VendorRepository vendorRepo, UserRepository userRepo) {
        this.vendorRepo = vendorRepo;
        this.userRepo = userRepo;
    }

    public Vendor createVendor(Long userId, Vendor vendor) {
        User user = userRepo.findById(userId).orElseThrow();
        vendor.setUser(user);
        vendor.setApproved(false);
        return vendorRepo.save(vendor);
    }
}
