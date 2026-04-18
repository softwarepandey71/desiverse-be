package com.ecommerce.desiverse.controller;

import com.ecommerce.desiverse.dto.OrderRequest;
import com.ecommerce.desiverse.entity.Order;
import com.ecommerce.desiverse.entity.OrderItem;
import com.ecommerce.desiverse.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository repo;

    // ✅ PLACE ORDER (JWT se email aayega)
    @PostMapping
    public Order place(@RequestBody OrderRequest request,
                       Authentication authentication) {

        String email = authentication.getName(); // 🔥 JWT se aaya

        Order order = new Order();
        order.setEmail(email);
        order.setAddress(request.getAddress());
        order.setTotal(request.getTotal());
        order.setStatus("PLACED");

        List<OrderItem> items = request.getItems().stream().map(i -> {
            OrderItem item = new OrderItem();
            item.setProductId(i.getProductId());
            item.setName(i.getName());
            item.setPrice(i.getPrice());
            item.setQty(i.getQty());
            item.setOrder(order);
            return item;
        }).toList();

        order.setItems(items);

        return repo.save(order);
    }

    // ✅ MY ORDERS ONLY
    @GetMapping
    public List<Order> myOrders(Authentication authentication) {

        String email = authentication.getName();

        return repo.findByEmail(email);
    }

    @GetMapping("/all")
    public List<Order> all() {
        return repo.findAll();
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam String status) {

        Order order = repo.findById(id).orElseThrow();

        order.setStatus(status);

        return repo.save(order);
    }
}
