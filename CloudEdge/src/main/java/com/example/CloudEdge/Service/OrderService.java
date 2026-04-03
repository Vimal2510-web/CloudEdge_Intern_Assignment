package com.example.CloudEdge.Service;

import java.util.List;
import java.util.Optional;
import com.example.CloudEdge.OrderEntity.Order;

public interface OrderService {
	
	Order createOrder(Order order);
	
	List<Order> getAllOrders();
	
	Optional<Order> getOrderById(Long id);
	
	Order updateOrder(Long id, Order order);
	
	void deleteOrderById(Long id);
	
	void deleteAll();

}
