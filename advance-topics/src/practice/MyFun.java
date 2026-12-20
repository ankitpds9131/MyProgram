package practice;

import java.util.function.Function;

public class MyFun implements Function<Integer, Integer>{

	@Override
	public Integer apply(Integer t) {
		System.out.println(t);
		return t*t;
	}

}
