package businessLogic;

import java.util.ArrayList;
import model.order;
import model.product;

public class productManagement {
	
	private ArrayList <product> productStorage = new ArrayList<product>();
	public productManagement() {
		loadProducts();
	}
	
	
	public void  loadProducts() {
		product p1 = new product("donut",1.0,300);
		product p2 = new product("cafe",1.5,50);
		product p3 = new product("te",1.2,10);
		product p4 = new product("croissant",1.5,300);
		productStorage.add(p1);
		productStorage.add(p2);
		productStorage.add(p3);
		productStorage.add(p4);
	}
	/**
	 * funcion para buscar producto por string
	 * @param productFromOrdername
	 * @return
	 */

	public product searchProductInMenu(String productName) {
		for(product currentProductOrder:productStorage) {
			if(currentProductOrder.getProductName().equalsIgnoreCase(productName.trim())) {
				return currentProductOrder;
			}
		}
		return null;
	}
}