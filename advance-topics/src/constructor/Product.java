package constructor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

	
	private String name;
	private String description;
	private Double price;
	private Integer quantity;
	private String category;
	private String brand;
	private Double rating;
	private Boolean available;
	private String color;
	
	
	public Product(Product product) {
		this(product.getName(),product.getDescription(),product.getPrice(),product.getQuantity(),product.getCategory(),product.getBrand(),product.getRating(),product.getAvailable(),product.getColor());
	}
	
	
	
	
	
}
