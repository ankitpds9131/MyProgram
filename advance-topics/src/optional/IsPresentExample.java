package optional;

import java.util.Optional;

public class IsPresentExample {
	
	public static void main(String[] args) {
		
		Optional<String> name = Optional.of(null);
		if(name.isPresent()) {
			System.out.println(name.get());
		}
	}

}
