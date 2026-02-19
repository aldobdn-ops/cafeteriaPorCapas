package model;
/**
 * clase abstracta producto contiene todo lo que tendran todos los productos
 * y luego heredaran cada uno con la posiblidad de añadir sus particulares atributos
 */
public abstract class product {

	private String productName; // no puede ser null ni vacio
	private double productPrice;// debe ser mayor que 0
	private int productKcal;
	protected String category;
	
	public product(){	
	}
	/**
	 * construye productos con nombre y precio
	 * @param productName
	 * @param productPrice
	 * @param productKcal
	 */
	public product(String productName,double productPrice){
        
		setProductName(productName);
		setProductPrice(productPrice);
	}
	public product(String productName,double productPrice,int productKcal){
		                                                                             
		setProductName(productName);
		setProductPrice(productPrice);
		setProductKcal(productKcal);;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) { // TODO poner que no puede estar el nombre null 
		if(productName==null|productName.isEmpty()) {
			throw new IllegalArgumentException("El nombre no puede estar vacío");
		}
		this.productName = productName;  //             igual que en el constructor
	}
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		if(productName==null|productName.isEmpty()) {
			throw new IllegalArgumentException("El producto no puede estar vacío");
		}
		this.productPrice = productPrice;
	}
	public int getProductKcal() {	
		return productKcal;
	}
	public void setProductKcal(int productKcal) {
		if(productKcal<0) {
			throw new IllegalArgumentException("Las kcal no pueden estar vacias");
		}
		this.productKcal = productKcal;
	}
	public abstract String getCategory();
	@Override
	public String toString() {
		return """
	            
	            ╔══════════════════════════════════════╗
	            ║              PRODUCTO                ║
	            ╠══════════════════════════════════════╣
	            ║  Nombre:   %s
	            ║  Precio:   %.2f €
	            ║  Kcal:    %d kcal
	            ╚══════════════════════════════════════╝
	            """.formatted(productName, productPrice, productKcal);

	}
	
}
