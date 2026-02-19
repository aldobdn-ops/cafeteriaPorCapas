package model;

import java.util.ArrayList;

import ObjectFactory.ObjectBuilder;
import businessLogic.orderManagement;
import businessLogic.productManagement;
/**
 * clase pedido representa el modelo pedido contiene sus atributos
 * y se forma con una estructura de productos que formara parte del pedido
 */
public class order {
	private String customerName;
	private ArrayList<product> orderProducts= new ArrayList<product>();       // Productos del pedido
    private double total;                   
    private static int orderNumber=1;
    private int orderId;
    private orderManagement orderManager;
    private Customer customer;
    private ObjectBuilder oBuilder;
	public order() {	
	}
    public order(ArrayList<product> orderProducts,Customer customer,ObjectBuilder oBuilder) {
		
		if(orderProducts==null|orderProducts.isEmpty()) {
			throw new IllegalArgumentException("No ha sido posible crear el pedido");
		}
		
		this.orderProducts=orderProducts;
		this.customer=customer;
		this.orderId=orderNumber;
		this.orderManager=oBuilder.getOrderManagement();
		this.oBuilder=oBuilder;
		orderNumber++;
		
	}
	
	public Customer getCustomer() {
		return customer;
	}

	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getOrderNumber() {
		return orderNumber;
	}
	public static void setOrderNumber(int orderNumber) {
		order.orderNumber = orderNumber;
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
	
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public void addProduct(product product) {
		orderProducts.add(product);
	}
	@Override
	/**
	 * funcion para formatear el pedido
	 */
	public String toString() {
		return """
	            
	            ╔══════════════════════════════════════╗
	            ║              PEDIDO : %d             ║
	            ╠══════════════════════════════════════╣
	            ║  Nombre:   %s
	            ║  Precio total pedido : %.2f €
	            ║  Kcal total del pedido:  %d kcal
	            ║  Contenido total pedido: %s
	            ╚══════════════════════════════════════╝
	            """.formatted(getOrderId(),customer.getCustomerName(), orderManager.orderAmountCalculator(this), orderManager.kcalAmountCalculator(this),orderManager.revealAllProducts(this) );

	}
}
