package com.ecommerce.desiverse.dto;

import com.ecommerce.desiverse.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private Role role;
}
