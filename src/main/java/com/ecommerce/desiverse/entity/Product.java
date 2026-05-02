package com.ecommerce.desiverse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private double price;

    private double discount;

    private int quantity;

    private String category;

    private String imageUrl;

    // 🔥 IMPORTANT: vendor ka product
    private String vendorEmail;

    // 🔥 Admin approval system
    private boolean approved;

    private Long vendorId;
}