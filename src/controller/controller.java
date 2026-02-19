package controller;
import java.util.ArrayList;


import businessLogic.CustomerManagement;
import businessLogic.orderManagement;
import businessLogic.productManagement;
import messagesForUser.messageForUser;
import model.Customer;
import model.order;
import model.product;
import persistency.TxtFile;
import validation.customerValidation;
import Interface.ICoffeShopView;
import ObjectFactory.ObjectBuilder;
import views.cafeteriaView;
/**
 * Clase controlador destinada a orquestar las funcionalidades de la app llamando
 * a las distintas clases segun necesite. Esa es su identidad, recibe datos depurados
 * y coordina las llamadas a las otras clases.
 */
public class controller {

	private productManagement pManager;
	private orderManagement oManager;
	private ICoffeShopView view;
	private messageForUser messageForUser;
	private CustomerManagement cManager;
	private ObjectBuilder objectBuilder;
	private TxtFile txtFile;

	public controller(ICoffeShopView view,messageForUser msg,ObjectBuilder oBuilder) { //constructor con los objetos que se usan en todos las clases
		this.view=view; //añado la vista directamente en el constructor porque se usa en todos los metodos
		this.messageForUser=msg;// lo mismo para messageforuser
		this.objectBuilder=oBuilder;// le pasamos el creador de objetos para que pueda crear objetos dinamicamente segun haga falta
	}
	//TODO HACER MOSTRAR MENU POR CATEGORIAS Y REGISTRAR HORA EN OPERACIONES
	/**
	 * funcion para procesar la opcion que desea hacer el usuario del menu prinicipal
	 */
	public void execute () {
		int option;
		do {
			loadProductObjetcs();
			option=view.showMenuAndReturnUserOption(view::showMainMenu,messageForUser); //pasamos el menu como runnable

			switch (option) {
			case 1 -> createOrder();
			case 2 -> showOrders();
			case 3 -> view.showAllMenuProducts(pManager.getHashProductStorage());
			case 4 -> view.showMenubyType(pManager.getProductStorage());
			case 5 -> deleteOrder();
			case 0 -> view.showMessage(messageForUser.exitingMessage());
			default -> view.showMessage(messageForUser.invalidOption());
			}
		} while (option != 0);			
	}
	/**
	 * funcion para crear el pedido
	 */
	public void createOrder() {
		loadCustomerObjects(); //cargamos dependencias cuando las necesitamos
		loadProductObjetcs();
		loadOrderObjects();
		loadPersistency();
		String orderProduct;
		ArrayList<product> orderProductList= new ArrayList<product>();
		Customer currentCustomer=cManager.buildCustomer(); //creador de clientes
			do {
				orderProduct=view.askCustomerAndGetAnswer(messageForUser.askForProductsMessage()); //pide producto y lo guardamos
				if(orderProduct.equalsIgnoreCase("fin")) {
					view.showMessage(messageForUser.endedOrderCreation());
				} 
				else {
				product productFound =pManager.searchProductInMenu(orderProduct); 
				if (productFound!=null) {
					orderProductList.add(productFound);
					messageForUser.productAddedMessage();
				}
				else {
					messageForUser.failAddingProductMessage();
				}
				}
			} while(!orderProduct.equalsIgnoreCase("fin"));
			if(orderProductList.isEmpty()) {
				view.showMessage(messageForUser.orderisEmptyMessage());
				return;
			}
			else {
			
			order currentOrder= new order(orderProductList,currentCustomer,objectBuilder);
			oManager.addOrder(currentOrder); //guarda el pedido en nuestra estructura de almacenamiento
			txtFile.saveOrder(currentOrder, "C:\\Users\\aldo_\\Desktop\\pedidos.txt"); //crea registro txt de pedidos	
		}
		}
	/**
	 * funcion para mostrar los pedidos actuales
	 */
	public void showOrders() {
		loadOrderObjects(); //carga objetos relacionados pedidos
		ArrayList<order> orderList=oManager.getOrderList();
		if(orderList.isEmpty()|orderList==null) {
			view.showMessage(messageForUser.noOrderYet());
		}
		else {
		view.showAllOrders(oManager.getOrderList());
		}
	}
	/**
	 * funcion para mostrar todos los productos del menu
	 */
	public void showProductMenu() {
		loadProductObjetcs();
		view.showAllMenuProducts(pManager.getHashProductStorage());
	}
	/**
	 * funcion para eliminar un pedido de al lista por numero
	 */
	public void deleteOrder() {
		ArrayList<order> orderListTest=(oManager.getOrderList());
		if (orderListTest.isEmpty()||orderListTest==null) {
			System.out.println(messageForUser.noOrderYet());
		}
		else {
		if(oManager.deleteOrder(view.askForOrderToDelete(oManager.getOrderList()))){
			messageForUser.showOrderMessageDeleted(); 
		} //muestra pedidos actuales recoge id del pedido a eliminar busca por id y elimina
		else {
		messageForUser.showOrderMessageNotDeleted();
		}
		}
	}
	/**
	 * metodo para cargar las dependencias para la funcionalidad relacionada al cliente
	 */
	private void loadCustomerObjects() {
		cManager=objectBuilder.getCustomerManagement();	
	}
	/**
	 * metodo para cargar las dependencias para la funcionalidad relacionada al producto
	 */
	private void loadProductObjetcs() {
		pManager=objectBuilder.getProductManagement();
	}
	/**
	 * metodo para cargar las dependencias para la funcionalidad relacionada a los pedidos
	 */
	private void loadOrderObjects() {
		oManager=objectBuilder.getOrderManagement();
	}
	private void loadPersistency() {
		txtFile=objectBuilder.getTxtPersistency();
	}
}