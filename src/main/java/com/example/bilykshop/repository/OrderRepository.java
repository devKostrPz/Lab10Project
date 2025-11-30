package com.example.bilykshop.repository;

import com.example.bilykshop.model.Order;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends CrudRepository<Order, Long> {}
