package constructor;

public class ProductService {

	
	public void updatePrdouct(Product product) {
	
		
		Product oldProduct = new Product(product);
		
		System.out.println(product);
		System.out.println(oldProduct);
	}
	
}
