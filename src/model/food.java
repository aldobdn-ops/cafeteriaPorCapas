package model;
/**
 * clase comida que extiende de la clase abstracta producto hereda sus atributos
 * y adquiere los propios
 */
public class food extends product {

	
	public food(String productName,double productPrice,int productKcal) {
		super(productName, productPrice, productKcal);
		this.category="food";
	}
	@Override
	public String getCategory() {
		return category;
	}

}
