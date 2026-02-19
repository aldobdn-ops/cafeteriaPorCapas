package businessLogic;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import model.drink;
import model.food;
import model.product;
/**
 * clase gestora de productos contiene las estructuras donde se guardan, metodo para cargarlos
 * y metodos auxiliares como buscar producto por string(nombre)
 */
public class productManagement {
	
	private ArrayList <product> productStorage = new ArrayList<product>();
	private HashMap<String,product > hashProductStorage = new HashMap<String,product>();
	public ArrayList<product> getProductStorage() {
		return productStorage;
	}
	/**
	 * constructor con loadProducts para que cuando instanciemos un objeto se carguen los productos al sistema
	 */
	public productManagement() {
		loadProducts();
	}
	/**
	 * método para cargar todos los productos y añadirlos nuestra estructuras
	 */
	public void  loadProducts() {
		List<product> products =List.of(
		new food("donut",1.5,300),
		new drink("cafe",1.5,20),
		new drink("te",1.2,5),
		new food("croissant",1.5,300),
		new drink("fanta",1.2,50),
		new food("cookie",1.5,300)
		);
		for(product p:products) {
			productStorage.add(p);
			hashProductStorage.put(p.getProductName(),p);
		}
	}
	
	public HashMap<String, product> getHashProductStorage() {
		return hashProductStorage;
	}
	public void setHashProductStorage(HashMap<String, product> hashProductStorage) {
		this.hashProductStorage = hashProductStorage;
	}
	/**
	 * funcion para buscar producto por string
	 * @param productFromOrdername
	 * @return si lo encuentra devuelve el producto como objeto si no lo encuentra devuelve null
	 */

	public product searchProductInMenu(String productName) {
		for(product currentProductOrder:productStorage) {
			if(currentProductOrder.getProductName().equalsIgnoreCase(productName.trim())) {
				return currentProductOrder;
			}
		}
		return null;
	}
	public void addProduct (product product) {
		
	}
}