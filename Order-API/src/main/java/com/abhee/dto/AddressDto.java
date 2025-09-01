package com.abhee.dto;

import lombok.Data;

@Data
public class AddressDto {
	
	
	private Integer id;
	private String houseNo;
	private String street ;
	private String city;
	private String state;
	private Integer zipCode;
	private String country;
	

}
