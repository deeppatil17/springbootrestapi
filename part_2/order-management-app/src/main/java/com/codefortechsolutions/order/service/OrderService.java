package com.codefortechsolutions.order.service;

import java.util.List;

import com.codefortechsolutions.order.dto.OrderResponse;

public interface OrderService {
	
	public List<OrderResponse> getOrders();

}
