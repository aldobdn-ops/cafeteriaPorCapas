package ObjectFactory;

import Interface.ICoffeShopView;
import businessLogic.CustomerManagement;
import businessLogic.orderManagement;
import messagesForUser.messageForUser;
import persistency.TxtFile;
import validation.customerValidation;
import businessLogic.productManagement;
import controller.controller;
import messagesForUser.messageForUser;
import businessLogic.orderManagement;
import views.cafeteriaView;
import validation.customerValidation;
import persistency.TxtFile;

/**
 * Primero realice la carga de objetos en el controlador pero me parecio poco escalable y util 
 * luego decidí cargar todo en el main pero vi innecesario cargar todos los objetos sin saber si iban 
 * a ser usados consumir memoria, etc. Asi que el fin de esta clase es fabricar los objetos que seran 
 * utilizados en el momento que se demanden, si ya existe se devuelve el mismo y si no existe lo crea 
 * y lo devuelve.
 */
public class ObjectBuilder {
		//private IPersistency persistency;
	    private ICoffeShopView view;
	    private messageForUser msg;
	    private CustomerManagement customerManagement;
	    private orderManagement orderManagement;
	    private productManagement productManagement;
	    private customerValidation customerValidation;
	    private controller controller;
	    private TxtFile txtFile;
	
	   /** public IPersistency getPersistency() {
	        if (persistency == null) {
	            persistency = new TxtFile();
	        }
	        return persistency;
	    }
		**/
	    // Vista
	    public ICoffeShopView getView() {
	        if (view == null) {
	            view = new cafeteriaView();
	        }
	        return view;
	    }
	
	    // Mensajes
	    public messageForUser getMessageForUser() {
	        if (msg == null) {
	            msg = new messageForUser();
	        }
	        return msg;
	    }
	
	    // Customer Management
	    public CustomerManagement getCustomerManagement() {
	        if (customerManagement == null) {
	            customerManagement = new CustomerManagement(getView(),getMessageForUser(),getCustomerValidation());
	        }
	        return customerManagement;
	    }
	
	    // Order Management
	    public orderManagement getOrderManagement() {
	        if (orderManagement == null) {
	            orderManagement = new orderManagement();
	        }
	        return orderManagement;
	    }
	
	    // Product Management
	    public productManagement getProductManagement() {
	        if (productManagement == null) {
	            productManagement = new productManagement();
	        }
	        return productManagement;
	    }
	    public customerValidation getCustomerValidation() {
	    	 if (customerValidation == null) {
	             customerValidation = new customerValidation();
	         }
	         return customerValidation;
	    }
	    public controller getController(ObjectBuilder oBuilder) {
	    	if (controller == null) {
	            controller = new controller(getView(),getMessageForUser(),oBuilder);
	        }
	        return controller;
	   }
	   public TxtFile getTxtPersistency() {
		   if (txtFile == null) {
	             txtFile = new TxtFile();
	         }
	         return txtFile;
	    }
		   
	   
}
	
