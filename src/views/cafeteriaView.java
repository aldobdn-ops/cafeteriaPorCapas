package views;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Scanner;

import businessLogic.productManagement;
import model.order;
import model.product;
import util.inputReader;

public class cafeteriaView {
		
		private Scanner sc = new Scanner(System.in);
		private inputReader inputManager = new inputReader();
		
		public cafeteriaView() {
			this.inputManager= new inputReader();
			this.sc= new Scanner(System.in);
			
		}
		/**funcion para mostrar menu y devolver opcion numerica pasada por el usuario
		 * 
		 * @param ShowMenu
		 * @return opcion escogida por el usuario
		 */
		public int showMenuAndReturnUserOption(Runnable ShowMenu) {
			ShowMenu.run();
			return inputManager.readEntero();
		}
		/**
		 * funcion para mostrar menu principal
		 */
		public void showMainMenu() {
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
		/**
		 * funcion para preguntar al cliente una respues en texto y devolver respuesta
		 * @param question pregunta al cliente
		 */
		public String askCustomerAndGetAnswer(String question) {
			return inputReader.readString(question);
		}
		public String askForProducts(){
			return inputReader.readString("Que desea tomar? (introduzca productos de uno en uno). Fin para finalizar pedido:");
		}
		/**
		 * funcion para mostrar todas los pedidos del arraylist de pedidos
		 * @param mainOrderList
		 */
		public void showAllOrders(ArrayList<order> mainOrderList) {
			
			for(order order:mainOrderList) {
				System.out.println(order.getCustomerName());
				System.out.println("Numero de pedido:" +order.getOrderNumber());
				showOrderProducts(order);
				
		}
		}
		public void showOrderProducts(order order) {
			for(product p:order.getOrderProducts()) {
				System.out.println(p.getProductName());
			}
		}
}