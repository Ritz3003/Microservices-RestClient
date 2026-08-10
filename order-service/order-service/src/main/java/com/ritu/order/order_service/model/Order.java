package com.ritu.order.order_service.model;

public class Order {
	private Long id;
	private String productName;
	private int Quantity;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public int getQuantity() {
		return Quantity;
	}
	public void setQuantity(int quantity) {
		Quantity = quantity;
	}
	public Order(Long id, String productName, int quantity) {
		super();
		this.id = id;
		this.productName = productName;
		Quantity = quantity;
	}
	
	
	

}
