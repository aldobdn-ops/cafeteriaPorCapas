package views;
import java.util.ArrayList;
import java.util.HashMap;
import Interface.ICoffeShopView;
import messagesForUser.messageForUser;
import model.drink;
import model.food;
import model.order;
import model.product;
import util.inputReader;

public class cafeteriaView implements ICoffeShopView { // mirar como hacer interfaces ivista y ivpersistencia
		
		private inputReader inputManager = new inputReader();
		
		public cafeteriaView() {
			this.inputManager= new inputReader();
			
		}
		/**funcion para mostrar menu y devolver opcion numerica pasada por el usuario
		 * 
		 * @param ShowMenu
		 * @return opcion escogida por el usuario
		 */
		@Override
		public int showMenuAndReturnUserOption(Runnable ShowMenu,messageForUser msg) {
			ShowMenu.run();
			return inputManager.readEntero(msg.chooseOption());
		}
		/**
		 * funcion para mostrar menu principal
		 */
		@Override
		public void showMainMenu() {
			System.out.println("===================================");
		    System.out.println("     ☕ Bienvenido a la Cafetería ☕");
		    System.out.println("===================================");
		    System.out.println(" 1️  Añadir pedidos");
		    System.out.println(" 2️  Mostrar pedidos");
		    System.out.println(" 3️  Mostrar menú completo");
		    System.out.println(" 4  Mostrar menú completo por categorias"); 
		    System.out.println(" 5  Atender pedido");
		    System.out.println(" 0️  Salir del programa");
		    System.out.println("===================================");
		}
		/**
		 * funcion para preguntar al cliente una respues en texto y devolver respuesta
		 * @param question pregunta al cliente
		 */
		@Override
		public String askCustomerAndGetAnswer(String question) {
			return inputReader.readString(question);
		}
		/**
		 * funcion para mostrar todas los pedidos del arraylist de pedidos
		 * @param mainOrderList
		 */
		@Override
		public void showAllOrders(ArrayList<order> mainOrderList) {
			for(order order:mainOrderList) {
				System.out.println(order);
		}
		}
		@Override
		/**
		 * funcion para mostrar todos los productos de un pedido
		 */
		public void showOrderProducts(order order) {
			for(product p:order.getOrderProducts()) {
				System.out.println(p.getProductName());
			}
		}
		@Override
		/**
		 * funcion para mostrar todos los productos del menu
		 */
		public void showAllMenuProducts(HashMap<String,product> menuProducts) {
			for(product p:menuProducts.values()) {
				System.out.println(p);
			}
		}
		@Override
		/**
		 * funcion que muestra todos los pedidos y pregunta al usuario que pedidio desea eliminar
		 */
		public int askForOrderToDelete(ArrayList <order> deleteOrderList) {
			System.out.println("Lista completa de pedidos :");
			showAllOrders(deleteOrderList);
			return inputManager.readEntero("Introduzca el número del pedido que desea eliminar");
		}
		/**
		 * funcion para mostrar mensaje a elegir en la clase mensaje
		 * @param msg
		 */
		@Override
		public void showMessage(String msg) {
			System.out.println(msg);
		}
		/**
		 * funcion para mostrar menus separodos por categoria
		 */
		@Override
		public void showMenubyType(ArrayList<product> menuProducts) {
			System.out.println("\n*** FOOD ***");
			for (product p:menuProducts) {
				if(p.getCategory().matches("food")) {
					System.out.println(p);
				}
			}
			System.out.println("\n*** DRINK ***");
			for (product p:menuProducts) {
				if(p.getCategory().matches("drink")) {
					System.out.println(p);
				}
			}
		}
	}
