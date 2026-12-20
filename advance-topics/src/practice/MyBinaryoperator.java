package practice;

import java.util.function.BinaryOperator;

public class MyBinaryoperator implements BinaryOperator<Integer> {

	@Override
	public Integer apply(Integer t, Integer u) {
		
		System.out.println(t+ "     "+u);
		
		return t+u;
	}

}
