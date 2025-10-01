package com.example.orderservice.controller;

import com.example.orderservice.model.Order;
import com.example.orderservice.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private List<Order> orders = new ArrayList<>();
    private RestTemplate restTemplate = new RestTemplate();
    private String userServiceUrl = "http://localhost:8080/api/users/";

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable int id) {
        return orders.stream()
                .filter(o -> o.getId() == id)
                .findFirst()
                .map(order -> {
                    try {
                        User user = restTemplate.getForObject(userServiceUrl + order.getUserId(), User.class);
                        return ResponseEntity.ok(new Object[]{order, user});
                    } catch (Exception e) {
                        return ResponseEntity.status(503).body("User service unavailable");
                    }
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        order.setId(orders.size() + 1);
        orders.add(order);
        return ResponseEntity.ok(order);
    }
}
