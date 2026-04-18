package com.ecommerce.desiverse.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shopName;
    private boolean approved;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

}
