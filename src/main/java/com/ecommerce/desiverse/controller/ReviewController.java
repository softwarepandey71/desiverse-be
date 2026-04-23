package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.entity.Review;
import com.ecommerce.desiverse.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin
public class ReviewController {

    @Autowired
    private ReviewRepository repo;

    @PostMapping
    public Review add(@RequestBody Review r) {
        return repo.save(r);
    }

    @GetMapping("/product/{id}")
    public List<Review> get(@PathVariable Long id) {
        return repo.findByProductId(id);
    }
}
