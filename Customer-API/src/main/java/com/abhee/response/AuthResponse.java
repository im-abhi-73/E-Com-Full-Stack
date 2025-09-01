package com.abhee.response;

import com.abhee.dto.CustomerDto;

import lombok.Data;


@Data
public class AuthResponse {
	
	private CustomerDto customer;
	
	private String token;
	

}
