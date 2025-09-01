package com.abhee.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class purchaseOrderResponse {
	
	
	private String razorpayOrderId;
	private String orderStatus;
	private String OrderTrackingNumber;

}
