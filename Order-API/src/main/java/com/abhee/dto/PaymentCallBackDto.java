package com.abhee.dto;

import lombok.Data;

@Data
public class PaymentCallBackDto {
	
	private String razorPayOrderId;        
	private String razorPayPaymentId; 
	private String razorPaySignature;
	

}
