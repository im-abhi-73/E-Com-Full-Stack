package com.abhee.entity;

import java.math.BigDecimal;
import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="product")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;
	
	private String productName;
	
	private String description;
	
	private String title;
	
	private BigDecimal unit_price;
	
	private String imageUrl;
	
	private Boolean active;
	
	private Integer unitInStock;
	
	private Date dateCreated;
	
	private Date lastUpdated;
	
	
	
	@ManyToOne
	@JoinColumn(name = "category_id",nullable = false)    
	private ProductCategory category;
	
	
	
	
	
	

}
