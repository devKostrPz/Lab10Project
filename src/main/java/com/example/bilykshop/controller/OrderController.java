package com.example.bilykshop.controller;

import com.example.bilykshop.model.Order;
import com.example.bilykshop.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<Order> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Order addOrder(@RequestBody Order order) {
        return repo.save(order);
    }
}
