package practice;

import java.util.function.Function;

public class MyEmpFun implements Function<Employee, String>{

	@Override
	public String apply(Employee t) {
		return t.getPost();
	}

}
