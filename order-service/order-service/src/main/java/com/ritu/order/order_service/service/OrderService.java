package com.ritu.order.order_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ritu.order.order_service.client.ProductClient;
import com.ritu.order.order_service.model.Order;
import com.ritu.order.order_service.model.ProductResponse;

@Service
public class OrderService {
	
	private ProductClient productClient;
	
	OrderService(ProductClient productClient){
		this.productClient = productClient;
	}
    public List<Order> getOrders() {
    	
    	return List.of(
				new Order(1L, "Laptop", 1),
				new Order(2L, "Mobile", 2),
				new Order(3L, "Keyboard", 3)
		);


    }

    public Order getOrderById(Long id) {

        return getOrders()
                .stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    // this method is used to get the product details for the order by product id.
    // it uses the ProductClient to call the product service and get the product details.
    
    public ProductResponse getProductsForOrdes(Long productId) {
    	
		return productClient.getProductById(productId);
    }
}


