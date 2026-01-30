package main;

import businessLogic.productManagement;
import views.cafeteriaView;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		productManagement productManager = new productManagement();
		productManager.loadProducts();
		cafeteriaView mainView = new cafeteriaView(productManager);
		mainView.start();
		
		
	}

}
