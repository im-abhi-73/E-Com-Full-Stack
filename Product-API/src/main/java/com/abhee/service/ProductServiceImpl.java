package com.abhee.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhee.dto.ProductCategoryDto;
import com.abhee.dto.ProductDto;
import com.abhee.entity.Product;
import com.abhee.entity.ProductCategory;
import com.abhee.mapper.ProductCategoryMapper;
import com.abhee.mapper.ProductMapper;
import com.abhee.repo.ProductCategoryRepo;
import com.abhee.repo.ProductRepo;


@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private ProductCategoryRepo categoryRepo;
	
	
	@Override
	public List<ProductCategoryDto> findAllCategories() {
		/*   
		  
		    Using For Loop. 
		 
		List<ProductCategory> categories = categoryRepo.findAll();
		
		List<ProductCategoryDto> dtoList = new ArrayList<>();
		
		for(ProductCategory category : categories) {
		   ProductCategoryDto dto = ProductCategoryMapper.convertToDto(category);
		     dtoList.add(dto);
		}
		
		             return dtoList;
		*/
		
		
		//  Using Stream API
		
		   return categoryRepo.findAll()
		                      .stream()
		                      .map(ProductCategoryMapper::convertToDto) 
		                      .collect(Collectors.toList()); 
		
		
	}

	@Override
	public List<ProductDto> findProductByCategoryId(Long id) {
		
		
		   return productRepo.findByCategoryId(id)
				             .stream()
				             .map(ProductMapper::convertToDto)
				             .collect(Collectors.toList());
		

	}

	@Override
	public ProductDto findByProductId(Long id) {
		/*
		Optional<Product> byId = productRepo.findById(id);
		
		if(byId.isPresent()) {
			Product product = byId.get();
			return ProductMapper.convertToDto(product);
		}
		
		return null;*/
		
		
		return productRepo.findById(id)
				          .map(ProductMapper::convertToDto)
				          .orElse(null);
		
	}
/*
	@Override
	public List<ProductDto> findByProductName(String productName) {
		
		
		return productRepo.findByProductNameContainingIgnoreCase(productName)
		           .stream()
		           .map(ProductMapper::convertToDto)
		           .collect(Collectors.toList());
		
	}
*/
	// for this when i search laptop or laptops.
	
	@Override
	public List<ProductDto> findByProductName(String productName) {

		    // normalize input
		    String keyword = productName.toLowerCase();
	
		    // if word ends with "s" (plural), strip it
		    if (keyword.endsWith("s")) {
		        keyword = keyword.substring(0, keyword.length() - 1);
		    }

	    return productRepo.findByProductNameContainingIgnoreCase(keyword)
	                      .stream()
	                      .map(ProductMapper::convertToDto)
	                      .collect(Collectors.toList());
	}

	
	
	
	
	
}
