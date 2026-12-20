package constructor;

public class Test {

	public static void main(String[] args) {
		
		ProductService productService = new ProductService();
		Product p1 = new Product("v","mm",600.99,5,"b","titan",5.00,true,"black");
		
		productService.updatePrdouct(p1);
		
	}
}
