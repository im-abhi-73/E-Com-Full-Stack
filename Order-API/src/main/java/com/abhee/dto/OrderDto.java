package com.abhee.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class OrderDto {
	
	
	private Integer orderId;	
	private String orderTrackingNO;
	private Integer totalQnty;
	private Double totalPrice;
	private String email;
	private String orderStatus;	
	private String razorPayOrderId;        // payment Initiated.
	private String razorPayPaymentId;      // payment Completed.
	private String invoiceUrl;
	private LocalDate deliveryDate;

}
