package com.example.bilykshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders") // order — зарезервоване слово SQL
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private ClothingItem item;

    private int quantity;

    public Order() {}
    public Order(Customer customer, ClothingItem item, int quantity) {
        this.customer = customer;
        this.item = item;
        this.quantity = quantity;
    }

    // getters/setters
    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public ClothingItem getItem() { return item; }
    public void setItem(ClothingItem item) { this.item = item; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
