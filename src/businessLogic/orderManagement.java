package businessLogic;
import java.util.ArrayList;
import model.order;
import model.product;
/**
 * clase para la gestion de pedidos. Contiene la estructura encargada de almacenarlos
 * y metodos para su gestion como son la eliminacion, calculadora de calorias por pedido,
 * calculadora de precios total por pedido etc.
 */
public class orderManagement {
	private ArrayList<order> orderList=new ArrayList<>();
	
	public orderManagement() {
	}
	public ArrayList<order> getOrderList() {
		return orderList;
	}
	public void setOrderList(ArrayList<order> orderList) {
		this.orderList = orderList;
	}
	/**
	 * funcion para añadir pedido a la unica lista de pedidos
	 * @param order
	 */
	public void addOrder(order order) {
		orderList.add(order);
	}
	/**
	 * funcion para borrar un pedido segun su numero de pedido
	 * @param orderNumber es el numero que introduce el usuario para borrar un pedido
	 * @return devuelve true si ha podido borrarlo false sino
	 */
	public boolean deleteOrder(int orderNumber) {
		for(order v:orderList) {
			if (orderNumber==v.getOrderId()) {
				orderList.remove(orderNumber-1);
				return true;
			}
		}
		return false;
	}
	/**
	 * funcion para contar el precio total de un pedido
	 * @param order
	 * @return
	 */
	public double orderAmountCalculator(order order) {
		double totalAmount=0;
		for(product p:order.getOrderProducts()) {
			totalAmount+=p.getProductPrice();
		}
		return totalAmount;
	}
	
	/**
	 * funcion para calcular el total de calorias del pedido
	 * @param order es el pedido el que deseamos calcular su total de calorias
	 * @return devuelve un int con el total de calorias
	 */
	public int kcalAmountCalculator(order order) {
		int totalKcal=0;
		for(product p:order.getOrderProducts()) {
			totalKcal+=p.getProductKcal();
		}
		return totalKcal;
	}
	/**
	 * funcion para mostrar todos los productos de un pedido
	 * @param order es el pedido que deseamos revelar todos los productos
	 * @return devuelve un string con todos los productos seguidos
	 */
	public String revealAllProducts(order order) {
		String totalProducts="";
		for(product p:order.getOrderProducts()) {
			String product = p.getProductName();
			totalProducts+= product + ", ";
		}
		totalProducts=totalProducts.substring(0,totalProducts.length()-2);
		return totalProducts;
	}
	
	
}
