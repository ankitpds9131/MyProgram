package optional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Q2map {
	public static void main(String[] args) {
		
		List<String> list1 = new ArrayList<>();
		list1.add("Ram");
		list1.add("Shyam");
		list1.add("Geeta");
		list1.stream().map(String::toUpperCase).forEach(System.out::println);
		
		
		List<String>list2 = new ArrayList<>();
		list2.add("Radha");
		list2.add("Radha");
		list2.add("Radha");
		
	
		
		List<List<String>>finalList = new ArrayList<>();
		finalList.add(list1);
		finalList.add(list2);
		List<String> collect = finalList.stream().flatMap(x->x.stream()).collect(Collectors.toList());
		System.out.println(collect);
	}

}
