package optional;

import java.util.Optional;

public class OfExample {
	public static void main(String[] args) {
		
		String s  ="Ankit";
		Optional<Object> of = Optional.of(s);
		System.out.println(of);
		
		//if value is null give NullPointerException
	}// outPut-Ankit

}
