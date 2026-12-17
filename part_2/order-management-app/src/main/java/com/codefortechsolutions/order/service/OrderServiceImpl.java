package com.codefortechsolutions.order.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codefortechsolutions.order.dto.OrderResponse;
import com.codefortechsolutions.order.model.OrderDetails;
import com.codefortechsolutions.order.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService{
	
	private final OrderRepository orderRepository;
	
	public OrderServiceImpl(OrderRepository orderRepository) {
		this.orderRepository=orderRepository;
	}

	@Override
	public List<OrderResponse> getOrders() {
		List<OrderDetails> orders=this.orderRepository.findAll();
		return orders.stream().map(this::toResponse).toList();
	}
	
	private OrderResponse toResponse(OrderDetails orderDetails) {
		return new OrderResponse(orderDetails.id(),orderDetails.productName(),orderDetails.quantity(),orderDetails.status());
	}

}
