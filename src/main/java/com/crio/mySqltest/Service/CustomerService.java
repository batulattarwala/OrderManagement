package com.crio.mySqltest.Service;

//package com.example.grocery.service;

import com.crio.mySqltest.model.Customer;
import com.crio.mySqltest.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepo;

    public CustomerService(CustomerRepository customerRepo) {
        this.customerRepo = customerRepo;
    }

    public List<Customer> getAll() {
        return customerRepo.findAll();
    }

    public Customer getById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public Customer save(Customer customer) {
        return customerRepo.save(customer);
    }

    public void delete(Long id) {
        customerRepo.deleteById(id);
    }
}

