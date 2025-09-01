package com.abhee.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhee.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {
	
	
	public Customer findByEmail(String Email);
	
	

}
