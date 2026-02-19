package businessLogic;

import java.util.ArrayList;
import Interface.ICoffeShopView;
import ObjectFactory.ObjectBuilder;
import messagesForUser.messageForUser;
import model.Customer;
import validation.customerValidation;
/**
 * clase destinada a la gestion de cliente con metodos como crear cliente y obtener
 * datos validos para su creacion
 */
public class CustomerManagement {
		private ArrayList<Customer> customerList= new ArrayList<Customer>();
		private messageForUser msg;
		private ICoffeShopView view;
		private customerValidation customerValidator;

		public CustomerManagement() {
			super();
		}
		public CustomerManagement(ICoffeShopView view,messageForUser msg,customerValidation cValidator) {
			super();
			this.view=view;
			this.msg=msg;
			this.customerValidator=cValidator;
		}
		/**
		 * funcion para crear un cliente
		 * @return devuelve el cliente ya formado
		 */
		public Customer buildCustomer() {
		    String customerName=getValidCustomerName();
		    String customerPhoneNumber=getValidPhoneNumber();
		    return new Customer(customerName, customerPhoneNumber);
		}
		public String getValidCustomerName(){
			while(true) {
			String customerName=view.askCustomerAndGetAnswer(msg.askForname());
			if(customerValidator.isAValidCustomerName(customerName)) {
				return customerName;
			}
			else {
				view.showMessage(msg.customerNameNotValid());
			}
			}
		}
		public String getValidPhoneNumber() {
			while(true) {
				String customerPhoneNumber=view.askCustomerAndGetAnswer(msg.askForPhoneNumber());
				if(customerValidator.isAPhoneNumber(customerPhoneNumber)) {
					return customerPhoneNumber;
				}
				else {
					view.showMessage(msg.phoneNumberNotValid());
				}
				}
			}
}

