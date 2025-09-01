package com.abhee.dto;

import java.sql.Date;	
import lombok.Data;

@Data
public class CustomerDto {
	
	
	
	private Integer customerId;
	
	private String customerName;

	private String email;
	
	private String password;
	
	private Long phoneNumber;
	
	private String passwordUpdated;
	
	private Date dateCreated;
	
	private Date lastUpdated;
	

}
