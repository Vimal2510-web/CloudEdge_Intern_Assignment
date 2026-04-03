package com.example.CloudEdge.ServiceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.CloudEdge.ExceptionHandler.ResourceNotFoundException;
import com.example.CloudEdge.OrderEntity.Order;
import com.example.CloudEdge.Repository.OrderRepository;
import com.example.CloudEdge.Service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{
	
	private final OrderRepository repository;
	
	public OrderServiceImpl(OrderRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
	public Order createOrder(Order order) {
		order.setCreatedDate(LocalDateTime.now());
		return repository.save(order);
	}

	

	@Override
	public List<Order> getAllOrders() {
		
		return repository.findAll();
	}

	@Override
	public Optional<Order> getOrderById(Long id) {
		
		
		return Optional.ofNullable(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found")));
	}

	@Override
	public Order updateOrder(Long id, Order order) {
		
		Order existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found" + id));
		
		
		existing.setCustomerName(order.getCustomerName());
		existing.setProductName(order.getProductName());
		existing.setQuantity(order.getQuantity());
		existing.setPrice(order.getPrice());
		existing.setStatus(order.getStatus());
		return repository.save(existing);
	}

	@Override
	public void deleteOrderById(Long id) {
		
		repository.deleteById(id);
	}

	@Override
	public void deleteAll() {
		// TODO Auto-generated method stub
		repository.deleteAll();
	}

}
