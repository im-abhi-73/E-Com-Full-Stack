package com.abhee.dto;

import lombok.Data;

@Data
public class ResetPasswordDto {
	
	
	private String customerName;

	private String email;
	
	private String oldPassword;
	
	private String newPassword;
	
	private String comformPassword;
	

}
