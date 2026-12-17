package com.codefortechsolutions.order.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
	
	@GetMapping("/api/orders")
	public List<OrderResponse> getOrders(){
		
		OrderResponse sampleOrder=new OrderResponse(100L,"Digital Keyboard",2,"CREATED");
		return List.of(sampleOrder);
		
	}
	
	public record OrderResponse(long id, String productName, int quantity, String status) {
		
	}

}
