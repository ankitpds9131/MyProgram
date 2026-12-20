package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test04 {
	public static void main(String[] args) {
		String s1= "Hello";
		Map<Character, Long> collect = s1.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x,Collectors.counting()));
		System.out.println(collect);
		
		
		List<Integer> asList = Arrays.asList(1,2,3,4,6,8);
		asList.sort((i1,i2)->i1.compareTo(i2));
		System.out.println(asList);
		
		List<String> asList2 = Arrays.asList("Ram","shyam","Aman","sita","Geeta");
		asList2.sort(null);;
	}

}
