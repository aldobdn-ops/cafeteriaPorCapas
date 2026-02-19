package Interface;
/**
 * interfaz persistencia contiene en este caso el metodo que se utiliza para guardar
 * los pediso en un txt
 */
import model.order;

public interface IPersistency {

	public void saveOrder(order Order,String file);
}
