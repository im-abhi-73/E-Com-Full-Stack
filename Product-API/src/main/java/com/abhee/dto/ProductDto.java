package com.abhee.dto;

import java.math.BigDecimal;
import java.sql.Date;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ProductDto {
	
	
	private String productId;
	
	private String productName;
	
	private String description;
	
	private String title;
	
	private BigDecimal unit_price;
	
	private String imageUrl;
	
	private Boolean active;
	
	private Integer unitInStock;
	
	private Date dateCreated;
	
	private Date lastUpdated;
	

}
