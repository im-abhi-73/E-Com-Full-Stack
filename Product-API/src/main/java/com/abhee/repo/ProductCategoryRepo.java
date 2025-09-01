package com.abhee.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhee.entity.ProductCategory;

public interface ProductCategoryRepo extends JpaRepository<ProductCategory, Long>{

}
