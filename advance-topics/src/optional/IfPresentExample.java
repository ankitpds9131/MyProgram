package optional;

import java.util.Optional;

public class IfPresentExample {
	public static void main(String[] args) {
		
		Optional<String> name = Optional.of("Ram");
		name.ifPresent(n->System.out.println(n.length()));
		System.out.println(name);
	}

}
