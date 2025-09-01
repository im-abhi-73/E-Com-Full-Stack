package com.abhee.service;

import java.util.List;

import com.abhee.dto.OrderDto;
import com.abhee.dto.PaymentCallBackDto;
import com.abhee.entity.Order;
import com.abhee.request.PurchaseOrderRequest;
import com.abhee.response.purchaseOrderResponse;


public interface OrderService {
	
	
	public purchaseOrderResponse createOrder(PurchaseOrderRequest orderRequest);
	
	public List<OrderDto>getOrderByEmail(String email);
	
	public purchaseOrderResponse updateOrder(PaymentCallBackDto paymentCallBackDto);
	
	

}
