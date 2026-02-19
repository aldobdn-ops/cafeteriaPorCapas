package persistency;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import model.Customer;
import model.order;
import model.product;
import Interface.IPersistency;
/**
 * clase para la persistencia de los pedidos en un archivo de texto txt
 */
public class TxtFile implements IPersistency {
	@Override
	public void saveOrder(order order, String file) {
	    try (FileWriter fw = new FileWriter(file, true);
	         BufferedWriter bw = new BufferedWriter(fw)) {

	        // Cabecera del pedido
	        bw.write("PEDIDO|" + order.getOrderId());
	        bw.newLine();

	        // Cliente
	        Customer c = order.getCustomer();
	        bw.write("CLIENTE|" + c.getCustomerName() +"|"+ c.getCustomerPhoneNumber());
	        bw.newLine();

	        // Productos
	        for (product p : order.getOrderProducts()) {
	            bw.write("PRODUCTO|" + p.getProductName() + "|" + p.getProductPrice());
	            bw.newLine();
	        }

	        bw.newLine(); // Separador entre pedidos

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
}
