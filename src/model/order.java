package model;

import java.util.ArrayList;

import businessLogic.productManagement;

public class order {
	private String customerName;
	private ArrayList<product> orderProducts= new ArrayList<product>();       // Productos del pedido
    private double total;                   // Total calculado
    private static int orderNumber=0;
          
	public order(){
	}
	public order(ArrayList<product> orderProducts,String costumerName) {
		
		if(orderProducts==null) {
			throw new IllegalArgumentException("El producto no está disponible");
		}
		this.orderProducts=orderProducts;
		setCostumerName(costumerName);
		this.orderNumber=orderNumber;
		orderNumber++;
	}
	
	public static int getOrderNumber() {
		return orderNumber;
	}
	public static void setOrderNumber(int orderNumber) {
		order.orderNumber = orderNumber;
	}
	private void showOrderProducts(order order) { //TODO	terminar el showOrder
		System.out.println("La lista de productos es :");
		for(product v:order.orderProducts) {
		   System.out.println("-"+v.getProductName());
		   
	   }
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCostumerName(String costumerName) {
		if(costumerName==null|costumerName.trim().isEmpty()) {
			throw new IllegalArgumentException("Nombre de cliente requerido");
		}
		this.customerName = costumerName;
	}
	public ArrayList<product> getOrderProducts() {
		return orderProducts;
	}
	public void setOrderProducts(ArrayList<product> orderProducts) {
		this.orderProducts = orderProducts;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
}
