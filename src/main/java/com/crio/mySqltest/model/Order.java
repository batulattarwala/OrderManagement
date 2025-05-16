package com.crio.mySqltest.model;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
@Entity
@Table(name = "orders")  // 'order' is a reserved SQL word
@Data
@Builder
public class Order {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Customer customer;

    @ManyToMany
    @JoinTable(
        name = "order_grocery_items",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "grocery_item_id")
    )
    private List<GroceryItem> groceryItems;

    private LocalDate orderDate;
    private Double totalPrice;

    // Getters, Setters, Constructors
}

