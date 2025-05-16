package com.crio.mySqltest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.mySqltest.model.Order;
public interface OrderRepository extends JpaRepository<Order,Long>{
    
}