package validation;
/**
 * clase que aloja las validaciones perteneciente a tipo cliente
 */
public class customerValidation {
	
	public customerValidation() {
	}
	/**
	 * funcion para validar si es un numero de telefono movil español valido
	 * @param customer
	 * @return
	 */
	public boolean isAPhoneNumber(String customerPhoneNumber) {
		if(customerPhoneNumber.matches("^[67]\\d{8}$")) {
			return true;
		}
		else {
			return false;
		}
	}
	/**
	 * funcion para comprobar si es un nombre de cliente valido
	 * @param customer
	 * @return
	 */
	public boolean isAValidCustomerName(String customerName) {
		if (customerName.isEmpty()|customerName==null) {
			return false;
		}	
			return customerName.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{3,}$"); //comprueba que es un string con minimo tres letras
	}
}
