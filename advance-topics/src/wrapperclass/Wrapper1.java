package wrapperclass;

import java.util.ArrayList;
import java.util.List;

public class Wrapper1 {
	public static void main(String[] args) {

		//In java, Wrapper class are used to convert primitive value to object and vice versa.
		
		//In Collection the like arrayList the require Object type only but not primitive type
		//so to convert primitive into object we are using Wrapper classes
		
		List<Integer> list = new ArrayList<>();
		
		Integer num = Integer.valueOf(10); //Boxing
		
		int intValue = num.intValue(); //UnBoxing
		
		//since java 5
		Integer num1 = 10; // AutoBoxing
		int intValue1 = num1;  //AutoUnboxing
		
		
		
		
		list.add(num);
		
		
	}

}
