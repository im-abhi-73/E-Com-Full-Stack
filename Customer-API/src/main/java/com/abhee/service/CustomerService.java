package com.abhee.service;

import com.abhee.dto.CustomerDto;
import com.abhee.dto.ResetPasswordDto;
import com.abhee.response.AuthResponse;

public interface CustomerService {
	
	
	public Boolean isEmailUnique(String email);
	
	public Boolean register(CustomerDto customerDto);
	
	public CustomerDto getCustomerByEmail(String Email);
	
	public Boolean resetPassword(ResetPasswordDto resetPasswordDto);
	
	public AuthResponse login(CustomerDto customerDto);
	
	public Boolean forgotPassword(String email);
	
	

}
