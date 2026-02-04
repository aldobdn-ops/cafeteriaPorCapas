package businessLogic;
import java.util.ArrayList;

import model.order;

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
	public void addOrder(order order) {
		orderList.add(order);
	}
}
//añadir producto al pedido
//añadir metodo para decir cantidad de productos del pedido