package com.codefortechsolutions.order.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.codefortechsolutions.order.dto.OrderRequest;
import com.codefortechsolutions.order.dto.OrderResponse;
import com.codefortechsolutions.order.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	private final  OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService=orderService;
	}
	
	@GetMapping()
	public List<OrderResponse> getOrders(){
		
		return orderService.getOrders();
		
	}
	
	 @PostMapping
	    public ResponseEntity<OrderResponse> createOrder( @Valid @RequestBody OrderRequest request) {
	        OrderResponse createdOrder = orderService.createOrder(request);
	        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
	                .path("/{id}")
	                .buildAndExpand(createdOrder.id())
	                .toUri();
     return ResponseEntity.created(location).body(createdOrder);
	    }

	
		@PutMapping("/{id}")
		public OrderResponse replaceOrder(@PathVariable("id") long id, @Valid @RequestBody OrderRequest request) {
			return orderService.replaceOrder(id, request);
		}

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteOrder(@PathVariable("id") long id) {
	        orderService.deleteOrder(id);
	        return ResponseEntity.noContent().build();
	    }

}
