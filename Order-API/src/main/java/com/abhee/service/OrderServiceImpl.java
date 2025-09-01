package com.abhee.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhee.dto.AddressDto;
import com.abhee.dto.CustomerDto;
import com.abhee.dto.OrderDto;
import com.abhee.dto.PaymentCallBackDto;
import com.abhee.entity.Address;
import com.abhee.entity.Customer;
import com.abhee.entity.Order;
import com.abhee.entity.OrderItem;
import com.abhee.repo.AddressRepo;
import com.abhee.repo.CustomerRepo;
import com.abhee.repo.OrderItemRepo;
import com.abhee.repo.OrderRepo;
import com.abhee.request.PurchaseOrderRequest;
import com.abhee.response.purchaseOrderResponse;

@Service 
public class OrderServiceImpl implements OrderService{
	
	
	@Autowired
	private OrderRepo orderRepo ;
	
	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private AddressRepo addressRepo;
	
	@Autowired
	private OrderItemRepo orderItemRepo;
	
	@Autowired
	private RazorPayService razorPayService;
	
	
	
	@Override
	public purchaseOrderResponse createOrder(PurchaseOrderRequest orderRequest) {
		
		CustomerDto customerDto = orderRequest.getCustomer();
		AddressDto addressDto = orderRequest.getAddress();
		OrderDto orderDto = orderRequest.getOrder();
		List<OrderItem> orderItemList = orderRequest.getOrderItem();
		
		//check customer present in DB and save if required.
		
		Customer c = customerRepo.findByEmail(customerDto.getEmail());
		if(c == null) {
			
			//TODO : Inter Service Communication (Feign Client)
			
			c = new Customer();
			c.setCustomerName(customerDto.getCustomerName());
			c.setEmail(customerDto.getEmail());
			c.setPhoneNumber(customerDto.getPhoneNumber());
			customerRepo.save(c);	
		}
		
		//save address
		
		Address address = new Address();
		
		address.setHouseNo(addressDto.getHouseNo());
		address.setStreet(addressDto.getStreet());
		address.setCity(addressDto.getCity());
		address.setState(addressDto.getState());
		address.setZipCode(addressDto.getZipCode());
		address.setCountry(addressDto.getCountry());
		address.setCustomer(c);                           //association mapping 

		addressRepo.save(address);
		
		//save order.
		
		Order newOrder = new Order();
		
		String orderTrackingNumber = generateOrderTrackingNumber();
		
		newOrder.setOrderTrackingNO(orderTrackingNumber);
		
		//create razorpay order and get order details
		
		com.razorpay.Order paymentOrder = razorPayService.createPaymentOrder(orderDto.getTotalPrice());
		newOrder.setRazorPayOrderId(paymentOrder.get("id"));
		newOrder.setOrderStatus(paymentOrder.get("status"));
		newOrder.setTotalPrice(orderDto.getTotalPrice());
		newOrder.setTotalQnty(orderDto.getTotalQnty());
		newOrder.setEmail(c.getEmail());
		
		newOrder.setCustomer(c);                           //association mapping.
		newOrder.setAddress(address);                     // association mapping.
		
		orderRepo.save(newOrder);
		
		
		//save order items
		
		for(OrderItem itemDto : orderItemList)
		{
			OrderItem item = new OrderItem();
			BeanUtils.copyProperties(itemDto,item);
			item.setOrder(newOrder);                    //association mapping
			orderItemRepo.save(item);		
		}
		
		//prepare and return response.
		
		/*purchaseOrderResponse response = new purchaseOrderResponse();
		
		response.setRazorpayOrderId(orderTrackingNumber);
		response.setOrderStatus(orderTrackingNumber);
		response.setOrderTrackingNumber(orderTrackingNumber);
		
		return response;*/
		
		//using builder design pattern.
		
		return purchaseOrderResponse.builder()
			                        .razorpayOrderId(paymentOrder.get("id"))
			                        .orderStatus(paymentOrder.get("status"))
			                        .OrderTrackingNumber(orderTrackingNumber)
			                        .build();

	}

	@Override
	public List<OrderDto> getOrderByEmail(String email) {
		
		List<OrderDto> dtosList  = new ArrayList<>();	
		
		List<Order> orderList = orderRepo.findByEmail(email);
		
		for(Order order : orderList) {
			
			OrderDto dto = new OrderDto();
			BeanUtils.copyProperties(order, dto);
			dtosList.add(dto);		
		}
		return dtosList;
	}

	@Override
	public purchaseOrderResponse updateOrder(PaymentCallBackDto paymentCallBackDto) {
		
		Order orderId = orderRepo.findByRazorPayOrderId(paymentCallBackDto.getRazorPayOrderId());
		
		if(orderId != null) {
			
			orderId.setOrderStatus("CONFIRMED");
			orderId.setDeliveryDate(LocalDate.now().plusDays(4));
			orderId.setRazorPayPaymentId(paymentCallBackDto.getRazorPayPaymentId());
			
			orderRepo.save(orderId);
		}
		return purchaseOrderResponse.builder()
                .razorpayOrderId(paymentCallBackDto.getRazorPayPaymentId())
                .orderStatus(orderId.getOrderStatus())
                .OrderTrackingNumber(orderId.getOrderTrackingNO())
                .build();
	}

	
	private String generateOrderTrackingNumber() {
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		String timestamp = sdf.format(new Date());
		
		String randomIdUUID = UUID.randomUUID().toString().substring(0,9).toUpperCase();
		
		//combine 	timetamp and uuid to from order tracking number
		
		return "OD"+timestamp+randomIdUUID;
	}
}



















