package views;

import java.util.Scanner;

import businessLogic.productManagement;
import model.order;
import util.inputReader;

public class cafeteriaView {
		private productManagement productManager;
		private Scanner sc = new Scanner(System.in);
		private order orderCreator= new order();
		private inputReader inputManager = new inputReader();
		public cafeteriaView() {
			
		}
		public cafeteriaView(productManagement productManager ) {
			this.productManager=productManager;
			
		}
		public void start() {
			int opcion;
			do {
				
				loadStartMenu();
				opcion=sc.nextInt();
	
				switch (opcion) {
				//case 1 -> addOrder();
				//case 2 -> mostrarPedidos();
				//case 3 -> mostrarMenuProductos();
				//case 4 -> atenderPedido();
				default -> System.out.println("Opcion invalida.");
				}
	
			} while (opcion != 0);
			System.out.println("Saliendo...");
				
	}
		public static void loadStartMenu() {
			System.out.println("===================================");
		    System.out.println("     ☕ Bienvenido a la Cafetería ☕");
		    System.out.println("===================================");
		    System.out.println(" 1️⃣  Añadir pedidos");
		    System.out.println(" 2️⃣  Mostrar pedidos");
		    System.out.println(" 3️⃣  Mostrar el menú");
		    System.out.println(" 4️⃣  Atender siguiente pedido");
		    System.out.println(" 0️⃣  Salir del programa");
		    System.out.println("===================================");
		    System.out.print("Seleccione una opción: ");
		}
		public void addOrder() {
			String costumerName = inputManager.readString("Introduzca el nombre del cliente");
			String pedidoCliente= inputManager.readString("Introduzca el pedido");
			order orderCreator.getOrderNumber()++= new order(costumerName,pedidoCliente);
			
			
		}
}