package com.codefortechsolutions.order.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.codefortechsolutions.order.model.OrderDetails;

@Repository
public class OrderRepository {
	
	private final List<OrderDetails> orderList=List.of(new OrderDetails(101L,"Digital Mouse",5,"CREATED"));
	
	public List<OrderDetails> findAll(){
		return orderList;
	}
}
