package controller;
import java.util.ArrayList;
import java.util.Scanner;
import businessLogic.orderManagement;
import businessLogic.productManagement;
import model.order;
import model.product;
import views.cafeteriaView;

public class controller {

	private order orderCreator;
	private productManagement productSearcher;
	private orderManagement orderManager;
	private cafeteriaView view;

	public controller() {
		super();
		this.view = new cafeteriaView();
		this.productSearcher=new productManagement();
		this.orderCreator= new order();
		this.orderManager= new orderManagement();
		
		
	}
	/**
	 * funcion para procesar la opcion que desea hacer el usuario del menu prinicipal
	 */
	public void execute () {
		int option;
		do {
			
			option=view.showMenuAndReturnUserOption(view::showMainMenu); //pasamos el menu como runnable

			switch (option) {
			case 1 -> createOrder();
			case 2 -> showOrders();
			//case 3 -> mostrarMenuProductos();
			//case 4 -> atenderPedido();
			default -> System.out.println("Opcion invalida.");
			}

		} while (option != 0);
		System.out.println("Saliendo...");
			
	}
	public void createOrder() {
		String costumerName=view.askCustomerAndGetAnswer("Introduce your name :");
		String orderProduct;
		ArrayList<product> orderProducts= new ArrayList<product>();
		
		do {
			orderProduct=view.askForProducts();
			
			if(productSearcher.searchProductInMenu(orderProduct)!=null) {
				orderProducts.add(productSearcher.searchProductInMenu(orderProduct));
			}
		} 
		while(!orderProduct.equalsIgnoreCase("fin"));
		order currentOrder= new order(orderProducts,costumerName);
		orderManager.addOrder(currentOrder);
	}
	public void showOrders() {
		view.showAllOrders(orderManager.getOrderList());
	}
	
}