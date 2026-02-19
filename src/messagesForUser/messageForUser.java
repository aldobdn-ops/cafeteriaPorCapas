package messagesForUser;
/**
 * clase destinada a guardar el contenido de los mensajes al usuario
 */
public class messageForUser {

	public messageForUser(){	
	}
	/**
	 * funcion para preguntar nombre al usuario
	 * @return devuelve un string con la pregunta
	 */
	public String askForname() {
		return "Introduzca su nombre ";
	}
	/**
	 * funcion para mostrar mensaje de finalizacion de pedido
	 * @return devuelve un string con conforme se ha terminado la creacion de pedido
	 */
	public String endedOrderCreation() {
		return "Creación de pedido finalizada";
	}
	
	public String noOrderYet() {
		return "No hay pedidos en curso";
	}
	public void showOrderMessageDeleted() {
		System.out.println("Pedido eliminado correctamente");
	}
	public void showOrderMessageNotDeleted() {
		System.out.println("Pedido no encontrado");
	}
	public void productAddedMessage() {
		System.out.println("Producto añadido correctamente");
	}
	public void failAddingProductMessage() {
		System.out.println("Producto no encontrado");
	}
	public String askForProductsMessage(){
		return ("Que desea tomar? (introduzca productos de uno en uno). Fin para finalizar pedido:");
	}
	public String orderisEmptyMessage() {
		return ("Creación de pedido finalizada sin productos añadidos.");
	}
	public String failCreatingOrdermessage() {
		return "El pedido no ha podido ser creado";
	}
	public String exitingMessage() {
		return "Saliendo ...";
	}
	public String invalidOption() {
		return "Opcion invalida.";
	}
	public String chooseOption() {
		return "Introduzca la opcion que desea ejecutar :";
	}
	public String askForPhoneNumber() {
		return "Introduzca su número de teléfono ";
	}
	public String customerNameNotValid() {
		return "Nombre de cliente introducido no válido. Vuelva a introducir un nombre válido para el cliente .";
	}
	public String phoneNumberNotValid() {
		return "Numero de teléfono introducido no válido";
	}
}
