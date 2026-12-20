package functional;

import java.util.function.Supplier;

public class Supplier1 {
	public static void main(String[] args) {
		Supplier<String>supplier = new Supplier<String>() {
			
			@Override
			public String get() {
				System.out.println("ooopp");
				return "data save";
			}
		};
		supplier.get();
	}

}
