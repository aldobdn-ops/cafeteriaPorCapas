package model;
/**
 * clase modelo cliente, unica responsabilidad representar a cliente con sus atributos
 */
public class Customer {
	private String customerName;
	private String customerPhoneNumber;
	
	public Customer(String customerName,String customerPhoneNumber) {
		this.customerName=customerName;
		this.customerPhoneNumber=customerPhoneNumber;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerPhoneNumber() {
		return customerPhoneNumber;
	}

	public void setCustomerPhoneNumber(String customerPhoneNumber) {
		this.customerPhoneNumber = customerPhoneNumber;
	}

}