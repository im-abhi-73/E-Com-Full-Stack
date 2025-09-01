package com.abhee.mapper;

import org.modelmapper.ModelMapper;

import com.abhee.dto.CustomerDto;
import com.abhee.entity.Customer;

public class CustomerMapper {
	
	
	
	public static  final ModelMapper modelMapper = new ModelMapper();
	
	public static CustomerDto convertToDto(Customer entity) {
		
		return modelMapper.map(entity,CustomerDto.class);
		
	}
	
	
	public static Customer convertToEntity(CustomerDto customerDto) {
		
		return modelMapper.map(customerDto, Customer.class);
		
	}
	
	
	

}
