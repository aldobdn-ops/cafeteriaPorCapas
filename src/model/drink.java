package model;
/**
 * clase bebida que extiende de la clase abstracta producto hereda sus atributos
 * y adquiere los propios
 */

public class drink extends product {

	public drink(String productName, double productPrice, int productKcal) {
		super(productName, productPrice, productKcal);
		this.category="drink";
	}
	@Override
	public String getCategory() {
		return category;
	}
	

}
