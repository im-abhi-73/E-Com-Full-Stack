package com.abhee.entity;

import java.time.LocalDate;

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
@Table(name = "order")
public class Order {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer orderId;
	
	private String orderTrackingNO;
	
	private Integer totalQnty;
	
	private Double	 totalPrice;
	
	private String email;
	
	private String orderStatus;
	
	private LocalDate deliveryDate;
	
	private String razorPayOrderId;        // payment Initiated.
	
	private String razorPayPaymentId;      // payment Completed.
	
	private String invoiceUrl;
	
	private LocalDate dateCreated;
	
	private LocalDate lastUpdated;
	
	        		///FK
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;
	
	@ManyToOne
	@JoinColumn(name="address_id")
	private Address address;
			
	

}

