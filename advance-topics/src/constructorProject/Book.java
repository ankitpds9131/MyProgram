package constructorProject;

import java.time.OffsetDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
@AllArgsConstructor
@Data
public class Book {
	private Integer bookId;
	private String author;
	private OffsetDateTime publishDate;
	private Double price;
	
	//book 1010
	//this 2020
	public Book (Book book) {
		this.bookId = book.bookId;
		this.author = book.author;
		this.publishDate = book.publishDate;
		this.price = book.price;
		
	}

}
