package com.abhee.repo;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhee.dto.ProductCategoryDto;
import com.abhee.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {
	
	
	//select * from product where categoryId = :categoryId;
	
	public List<Product>findByCategoryId(Long categoryId);
	
	
	//select * from product where name like '%name%'
	
	public List<Product> findByProductNameContainingIgnoreCase(String productName);


}
