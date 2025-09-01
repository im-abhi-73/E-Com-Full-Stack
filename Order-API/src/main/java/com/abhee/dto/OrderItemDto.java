package com.abhee.dto;

import lombok.Data;

@Data
public class OrderItemDto {
	
	
	
	private Integer orderItemId;	
	private String imageUrl;	
	private Double unitPrice;
	private Integer quntity;
	private String productName;
	
	

}
