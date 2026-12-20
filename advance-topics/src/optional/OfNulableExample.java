package optional;

import java.util.Optional;

public class OfNulableExample {
	public static void main(String[] args) {
		
		String s =null;
		Optional<Object> name = Optional.ofNullable(s);
		boolean present = name.isPresent();
		System.out.println(present);
		
	}

}
