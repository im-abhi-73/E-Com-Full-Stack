package com.abhee.request;

import java.util.List;

import com.abhee.dto.AddressDto;
import com.abhee.dto.CustomerDto;
import com.abhee.dto.OrderDto;
import com.abhee.entity.OrderItem;

import lombok.Data;

@Data
public class PurchaseOrderRequest {
	
	private CustomerDto customer;
	
	private AddressDto address;
	
	private OrderDto  order;
	
	private List<OrderItem> orderItem;
	
	

}
