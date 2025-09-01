package com.abhee.mapper;

import org.modelmapper.ModelMapper;

import com.abhee.dto.ProductDto;
import com.abhee.entity.Product;

public class ProductMapper {
	
	
	public static  final ModelMapper modelMapper = new ModelMapper();
	
	public static ProductDto convertToDto(Product entity) {
		
		return modelMapper.map(entity,ProductDto.class);
		
	}
	
	
	
	public static Product convertToEntity(ProductDto productDto) {
		
		return modelMapper.map(productDto, Product.class);
		
	}
	
	
	

}
