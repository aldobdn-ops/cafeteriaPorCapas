package controller;

import businessLogic.orderManagement;
import model.order;
import model.product;

public class controller {

	private int orderCounter=1;
	private order orderCreator= new order();
	private product productManager=new product();
	private orderManagement orderManager= new orderManagement();
	
	public controller() {
		super();
	}
	public controller(order orderCreator, product productManager) {
		super();
		this.orderCreator = orderCreator;
		this.productManager = productManager;
	}
	
	public void createOrder(String productName,String costumerName) {
		order orderCounter= new order(productName,costumerName);
		orderManager.addOrder(orderCounter);
}
}