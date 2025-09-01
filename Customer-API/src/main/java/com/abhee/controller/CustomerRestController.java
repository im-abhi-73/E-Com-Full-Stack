package com.abhee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.abhee.dto.CustomerDto;
import com.abhee.dto.ResetPasswordDto;
import com.abhee.response.ApiResponse;
import com.abhee.response.AuthResponse;
import com.abhee.service.CustomerService;

import jakarta.websocket.server.PathParam;

@RestController
public class CustomerRestController {
	
	
	@Autowired
	private CustomerService service;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@RequestBody CustomerDto customerDto){
		 
		
		ApiResponse<String> response = new ApiResponse<>();
		
		//chacking Email is Unique or Not
		
		Boolean emailUnique = service.isEmailUnique(customerDto.getEmail());
		
		if(!emailUnique) {
			
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("Duplicate Email");
		
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
		}
		
		Boolean register = service.register(customerDto);
	
		if(register) {
			
			response.setStatus(201);
			response.setMessage("Success");
			response.setData("Registration Success");
			
			return new ResponseEntity<>(response,HttpStatus.CREATED);

		}else {
			
			response.setStatus(500);
			response.setMessage("Failed");
			response.setData("Registration Failed");
			
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>>login(@RequestBody CustomerDto customerDto){
		
		   AuthResponse authResponse = service.login(customerDto);
		   ApiResponse<AuthResponse> response = new ApiResponse<>();
		
		if(authResponse != null) {
			
			response.setStatus(200);
			response.setMessage("Login Success");
			response.setData(authResponse);	
			
			return new ResponseEntity<ApiResponse<AuthResponse>>(response,HttpStatus.OK);
			
		}else {
			
			response.setStatus(400 );
			response.setMessage("Invalid Username or Password");
			response.setData(null);	
			
			return new ResponseEntity<ApiResponse<AuthResponse>>(response,HttpStatus.BAD_REQUEST);	
		}	
	}
	
	/*
	@PostMapping("/reset-password")
	public ResponseEntity<ApiResponse<String>> resetPassword(@RequestBody ResetPasswordDto resetPasswordDto){
		 	
		   ApiResponse<String> response = new ApiResponse<>();	 
		   CustomerDto customer = service.getCustomerByEmail(resetPasswordDto.getEmail());
		   
		   if(!passwordEncoder.matches(customer.getPassword(), resetPasswordDto.getOldPassword())) {
			   
				response.setStatus(400);
				response.setMessage("Failed");
				response.setData("Old Password is Incorrect !");
				
				return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);	
	  
		   }
		     
		   Boolean status = service.resetPassword(resetPasswordDto);
		if(status) {
			
			response.setStatus(201);
			response.setMessage("Success");
			response.setData("Password Updated");
			
			return new ResponseEntity<>(response,HttpStatus.OK);

			
		}else {
			
			response.setStatus(500);
			response.setMessage("Failed");
			response.setData("Password Reset Failed !");
			
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);	
		}	
	}*/
	
	
	
	
	@PostMapping("/reset-password")
	public ResponseEntity<ApiResponse<String>> resetPassword(@RequestBody ResetPasswordDto resetPasswordDto) {

	    ApiResponse<String> response = new ApiResponse<>();
	    CustomerDto customer = service.getCustomerByEmail(resetPasswordDto.getEmail());

	    // Fix #1 - Correct order
	    if (!passwordEncoder.matches(resetPasswordDto.getOldPassword(), customer.getPassword())) {
	        response.setStatus(400);
	        response.setMessage("Failed");
	        response.setData("Old Password is Incorrect !");
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }

	    Boolean status = service.resetPassword(resetPasswordDto);
	    if (status) {
	        // Fix #2 - Consistent response
	        response.setStatus(200);
	        response.setMessage("Success");
	        response.setData("Password Updated");
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        response.setStatus(500);
	        response.setMessage("Failed");
	        response.setData("Password Reset Failed !");
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	
	@GetMapping("/forgot-password/{email}")
	public ResponseEntity<ApiResponse<String>> forgotPassword(@PathVariable String email){
		 	
		   ApiResponse<String> response = new ApiResponse<>();	 
		  Boolean status = service.forgotPassword(email);

		if(status) {
			
			response.setStatus(200);
			response.setMessage("Success");
			response.setData("Email Send To Reset Password");
			
			return new ResponseEntity<>(response,HttpStatus.OK);

			
		}else {
			
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("Account is Not Found !");
			
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);	
		}	
	}
	
	
	
	
	
}
