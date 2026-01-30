package businessLogic;
import java.util.ArrayList;

import model.order;

public class orderManagement {
	private ArrayList<order> orderList=new ArrayList<>();
	
	public orderManagement() {
	}
	public void showAllOrders() {
		for(order v:orderList) {
			System.out.println(v.getOrderNumber());
			System.out.println(v.getCostumerName());
			System.out.println(v.getOrderProducts());
			System.out.println(v.getTotal());
		}
	}
	public void addOrder(order order) {
		orderList.add(order);
	}
}
//añadir producto al pedido
//añadir metodo para decir cantidad de productos del pedido