package com.ecommerce.desiverse.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"userId", "productId"})
})
public class CartItem {

    @Id   // ✅ Correct wala Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private Long userId;
    private int quantity;
}