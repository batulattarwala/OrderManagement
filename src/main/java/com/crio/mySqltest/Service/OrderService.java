package com.crio.mySqltest.Service;
//package com.example.grocery.service;

import com.crio.mySqltest.model.Customer;
import com.crio.mySqltest.model.GroceryItem;
import com.crio.mySqltest.model.Order;
import com.crio.mySqltest.repository.CustomerRepository;
import com.crio.mySqltest.repository.GroceryItemRepository;
import com.crio.mySqltest.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final GroceryItemRepository itemRepo;

    public OrderService(OrderRepository orderRepo, CustomerRepository customerRepo, GroceryItemRepository itemRepo) {
        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
        this.itemRepo = itemRepo;
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    public Order getById(Long id) {
        return orderRepo.findById(id).orElse(null);
    }

    public Order create(Long customerId, List<Long> itemIds) {
        Customer customer = customerRepo.findById(customerId).orElse(null);
        List<GroceryItem> items = itemRepo.findAllById(itemIds);
        double total = items.stream().mapToDouble(GroceryItem::getPrice).sum();

        Order order = Order.builder()
                .customer(customer)
                .groceryItems(items)
                .orderDate(LocalDate.now())
                .totalPrice(total)
                .build();

        return orderRepo.save(order);
    }

    public void delete(Long id) {
        orderRepo.deleteById(id);
    }
}


