package com.codefortechsolutions.order.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codefortechsolutions.order.dto.OrderResponse;
import com.codefortechsolutions.order.service.OrderService;

@RestController
public class OrderController {
	
	private final  OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService=orderService;
	}
	
	@GetMapping("/api/orders")
	public List<OrderResponse> getOrders(){
		
		return orderService.getOrders();
		
	}
	
	

}
