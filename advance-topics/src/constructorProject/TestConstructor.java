package constructorProject;

import java.time.OffsetDateTime;

public class TestConstructor {
	public static void main(String[] args) {
		Book b1 = new Book(1, "Ram", OffsetDateTime.now(), 1000.00);
		Book b2 = new Book(b1);
		System.out.println(b1);
		System.out.println(b2);
		b2.setAuthor("raja");
		System.out.println(b1.getAuthor());
		
	}
}
