package com.example.bilykshop.controller;

import com.example.bilykshop.model.Customer;
import com.example.bilykshop.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<Customer> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return repo.save(customer);
    }
}
