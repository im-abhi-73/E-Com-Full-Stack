package com.abhee.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhee.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Integer> {
	
	
	public Order findByRazorPayOrderId(String razorPayOrderId);
	
	public List<Order> findByEmail(String email);

}
