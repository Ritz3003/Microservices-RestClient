package com.ritu.order.order_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ritu.order.order_service.model.Order;
import com.ritu.order.order_service.model.ProductResponse;
import com.ritu.order.order_service.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@GetMapping
	public List<Order> getOrders() {

		return orderService.getOrders();
	}

	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable Long id) {

		return orderService.getOrderById(id);
	}
	
	@GetMapping("/product/{productId}")
	public ProductResponse getProductsForOrdes(@PathVariable Long productId) {
		return orderService.getProductsForOrdes(productId);
	}

}
