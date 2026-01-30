package model;

import java.util.ArrayList;

public class product {

	private String productName; // no puede ser null ni vacio
	private double productPrice;// debe ser mayor que 0
	private int productKcal;
	public product(){
		
	}
	/**
	 * construye productos con nombre y precio
	 * @param productName
	 * @param productPrice
	 * @param productKcal
	 */
	public product(String productName,double productPrice,int productKcal){
		                                                                             
		setProductName(productName);
		setProductPrice(productPrice);
		setProductKcal(productKcal);;
	}
	private product buildProduct(String productName,double productPrice,int productKcal) {
		return new product (productName,productPrice,productKcal);
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) { // TODO poner que no puede estar el nombre null 
		if(productName==null|productName.isEmpty()) {
			throw new IllegalArgumentException("El nombre no puede estar vacío");
		}
		this.productName = productName;  //             igual que en el constructor
	}
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		if(productName==null|productName.isEmpty()) {
			throw new IllegalArgumentException("El producto no puede estar vacío");
		}
		this.productPrice = productPrice;
	}
	public int getProductKcal() {
		
		return productKcal;
	}
	public void setProductKcal(int productKcal) {
		if(productKcal==0) {
			throw new IllegalArgumentException("Las kcal no pueden estar vacias");
		}
		this.productKcal = productKcal;
	}
		//TODO aplicar toString sobrescibirlo con override 
		//añadir metodo para añadir productos al pedido
		//
}
