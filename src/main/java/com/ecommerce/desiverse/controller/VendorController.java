package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.Vendor;
import com.ecommerce.desiverse.service.VendorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vendors")
public class VendorController {

    private final VendorService service;

    public VendorController(VendorService service) {
        this.service = service;
    }

    @PostMapping("/{userId}")
    public Vendor create(@PathVariable Long userId, @RequestBody Vendor vendor) {
        return service.createVendor(userId, vendor);
    }
}
