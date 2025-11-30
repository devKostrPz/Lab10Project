package com.example.bilykshop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.bilykshop.model.ClothingItem;
import com.example.bilykshop.model.Customer;
import com.example.bilykshop.model.Order;
import com.example.bilykshop.repository.ClothingItemRepository;
import com.example.bilykshop.repository.CustomerRepository;
import com.example.bilykshop.repository.OrderRepository;

@SpringBootApplication
public class BilykShopApplication implements CommandLineRunner {

    @Autowired
    private ClothingItemRepository itemRepo;

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private OrderRepository orderRepo;

    public static void main(String[] args) {
        SpringApplication.run(BilykShopApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Customer c1 = customerRepo.save(new Customer("Олена", "olena@example.com"));
        Customer c2 = customerRepo.save(new Customer("Марія", "maria@example.com"));

        ClothingItem i1 = itemRepo.save(new ClothingItem("Сукня", "Сукня", 1299.99, "images/dress1.jpg"));
        ClothingItem i2 = itemRepo.save(new ClothingItem("Блузка", "Топ", 599.99, "images/blouse1.jpg"));

        orderRepo.save(new Order(c1, i1, 1));
        orderRepo.save(new Order(c2, i2, 2));
    }
}