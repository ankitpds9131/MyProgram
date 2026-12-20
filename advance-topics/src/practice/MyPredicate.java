package practice;

import java.util.function.Predicate;

public class MyPredicate implements Predicate<Workers>{

	@Override
	public boolean test(Workers w) {
		return w.getName().startsWith("A");
	}

}
