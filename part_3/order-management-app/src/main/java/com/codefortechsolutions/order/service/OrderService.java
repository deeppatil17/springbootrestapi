package com.codefortechsolutions.order.service;

import java.util.List;

import com.codefortechsolutions.order.dto.OrderRequest;
import com.codefortechsolutions.order.dto.OrderResponse;

public interface OrderService {
	
	 		List<OrderResponse> getOrders();
		    OrderResponse getOrder(long id);
		    OrderResponse createOrder(OrderRequest request);
		    OrderResponse replaceOrder(long id, OrderRequest request);
		    void deleteOrder(long id);


}
