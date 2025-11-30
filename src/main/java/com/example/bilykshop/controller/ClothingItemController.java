package com.example.bilykshop.controller;

import com.example.bilykshop.model.ClothingItem;
import com.example.bilykshop.repository.ClothingItemRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
public class ClothingItemController {

    private final ClothingItemRepository repo;

    public ClothingItemController(ClothingItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<ClothingItem> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public ClothingItem addItem(@RequestBody ClothingItem item) {
        return repo.save(item);
    }
}
