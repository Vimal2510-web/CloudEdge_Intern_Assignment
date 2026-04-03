package com.example.CloudEdge.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CloudEdge.OrderEntity.Order;
import com.example.CloudEdge.Service.OrderService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/orders")
public class OrderController {
	
	private final OrderService service;

	public OrderController(OrderService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public Order createOrder(@Valid @RequestBody Order order) {
		return service.createOrder(order);
	}
	
	@GetMapping
	public List<Order> getOrders(){
		return service.getAllOrders();
	}
	
	@GetMapping("/{id}")
	public Optional<Order> getOrder(@PathVariable Long id){
		return service.getOrderById(id);
	}
	
	@PutMapping("/{id}")
	public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
		return service.updateOrder(id, order);
	}
	
	@DeleteMapping("/{id}")
	public String deleteOrder(@PathVariable Long id) {
		service.deleteOrderById(id);
		
		return "Order deleted successfully";
	}
	
	@DeleteMapping("/deleteAll")
	public String deleteAll() {
		service.deleteAll();
		return "All Orders deleted Successfully";
	}
}
