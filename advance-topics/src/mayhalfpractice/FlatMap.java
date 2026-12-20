package mayhalfpractice;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FlatMap {

	public static void main(String[] args) {

		List<String> list1 = Arrays.asList("Ashsih", "Ankit", "Sunil", "Rohit");

		List<String> list2 = Arrays.asList("Suryansh", "Sumit", "Sohit");

		List<List<String>> combineList = Arrays.asList(list1, list2);

		List<String> collect = combineList.stream().flatMap(x -> x.stream()).collect(Collectors.toList());
		System.out.println(collect);
		
		
		Map<String, List<String> > studentMap = new HashMap<>();
		
		studentMap.put("First", Arrays.asList("Ashish","Ankit","Rohan"));
		
		List<String> secondClassList = Arrays.asList("Sohan","Sumit","Anjali");
		
		studentMap.put("Second", secondClassList);
		
		
		List<String> thiredClassList = Arrays.asList("Rahul","Pnkny","Mohan");

		
		studentMap.put("Third", thiredClassList);
		
		
		System.out.println(studentMap);
		
		Collection<List<String>> values = studentMap.values();
		System.out.println(values);
		
		List<String> collect2 = values.stream().flatMap(x->x.stream()).collect(Collectors.toList());
		System.out.println(collect2);
		
		
		

	}

}
