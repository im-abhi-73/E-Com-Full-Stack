package com.abhee.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhee.entity.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Integer> {

}
