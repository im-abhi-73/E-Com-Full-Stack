package com.abhee.service;

import java.util.List;

import com.abhee.dto.ProductCategoryDto;
import com.abhee.dto.ProductDto;

public interface ProductService {
	
	
	public List<ProductCategoryDto>findAllCategories();
	
	public List<ProductDto>findProductByCategoryId(Long id);
	
	public List<ProductDto> findByProductName(String productName);
	
	public ProductDto findByProductId(Long id);
	

}
