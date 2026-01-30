package model;

import java.util.ArrayList;

import businessLogic.productManagement;

public class order {
	private product product;
	private String costumerName;
	private ArrayList<product> orderProducts= new ArrayList<product>();       // Productos del pedido
    private double total;                   // Total calculado
    private productManagement productManager=new productManagement();
	private int orderNumber;
          
	public order(){
	}
	public order(String product,String costumerName,int orderNumber) {
		
		if(product==null|product.trim().isEmpty()) {
			throw new IllegalArgumentException("El producto no puede estar vacío");
		}
		this.orderNumber=orderNumber;
		this.product=productManager.searchProductInMenu(product);
		setCostumerName(costumerName);
	}
	
	private void showOrderProducts(order order) { //TODO	terminar el showOrder
		System.out.println("La lista de productos es :");
		for(product v:order.orderProducts) {
		   System.out.println("-"+v.getProductName());
		   
	   }
	}
	public int getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
	public product getProduct() {
		return product;
	}
	public void setProduct(product product) {
		this.product = product;
	}
	public String getCostumerName() {
		return costumerName;
	}
	public void setCostumerName(String costumerName) {
		if(costumerName==null|costumerName.trim().isEmpty()) {
			throw new IllegalArgumentException("Nombre de cliente requerido");
		}
		this.costumerName = costumerName;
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
