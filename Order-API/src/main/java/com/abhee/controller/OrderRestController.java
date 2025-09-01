package com.abhee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.abhee.service.OrderService;
import com.abhee.service.RazorPayService;

@RestController
public class OrderRestController {
	
	
	@Autowired
	private OrderService orderService;
	
	@Autowired
	private RazorPayService razorPayService;

}
