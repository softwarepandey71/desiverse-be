package com.ecommerce.desiverse.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private String address;
    private double total;
    private List<OrderItemRequest> items;
}
