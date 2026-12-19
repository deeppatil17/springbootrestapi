package com.codefortechsolutions.order.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codefortechsolutions.order.dto.OrderRequest;
import com.codefortechsolutions.order.dto.OrderResponse;
import com.codefortechsolutions.order.exception.OrderNotFoundException;
import com.codefortechsolutions.order.model.OrderDetails;
import com.codefortechsolutions.order.repository.OrderRepository;

@Service
@Transactional(readOnly = true)
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;

	public OrderServiceImpl(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	@Override
	public List<OrderResponse> getOrders() {
		List<OrderDetails> orders = this.orderRepository.findAll();
		return orders.stream().map(this::toResponse).toList();
	}

	private OrderResponse toResponse(OrderDetails orderDetails) {
		return new OrderResponse(orderDetails.getId(), orderDetails.getProductName(), orderDetails.getQuantity(),
				orderDetails.getStatus().name());
	}

	@Override
	@Transactional
	public OrderResponse createOrder(OrderRequest request) {
		OrderDetails order = new OrderDetails(request.productName(), request.quantity());
		return toResponse(orderRepository.save(order));
	}

	@Override
	@Transactional
	public OrderResponse replaceOrder(long id, OrderRequest request) {
		OrderDetails order = findOrder(id);
		order.replaceDetails(request.productName(), request.quantity());
		return toResponse(order);
	}

	private OrderDetails findOrder(long id) {
		return orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
	}

	@Override
	@Transactional
	public void deleteOrder(long id) {
		orderRepository.delete(findOrder(id));
	}
	
	@Override
    public OrderResponse getOrder(long id) {
        return toResponse(findOrder(id));
    }


}
