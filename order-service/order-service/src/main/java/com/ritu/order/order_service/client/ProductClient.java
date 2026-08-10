package com.ritu.order.order_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.ritu.order.order_service.model.ProductResponse;

@Component
public class ProductClient {
	
	private RestClient restClient;
	
	// this is the constructor for the ProductClient class. 
	//It initializes the RestClient with the base URL of the product service.
	
	  public ProductClient() {
	        this.restClient = RestClient.builder()
	                .baseUrl("http://localhost:9091")
	                .build();
	    }
	  // this method is used to get the product details by product id.
	  // the product response should be same as the product response in the product service.
	  public ProductResponse getProductById(Long productId) {

	        return restClient.get()
	                .uri("/products/{id}", productId)
	                .retrieve()
	                .body(ProductResponse.class);
	    }


}
