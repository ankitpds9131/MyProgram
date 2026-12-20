package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Students {
	public static void main(String[] args) {
		String s1 = "Hello User Hello";
		Map<Character, Long> collect = s1.chars().filter(Character::isAlphabetic).mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x,Collectors.counting()));
		System.out.println(collect);
		
		
		List<Integer> asList = Arrays.asList(1,2,4,5,6,7,45,6);
		asList.sort(Integer::compareTo);
		System.out.println(asList);
		
		asList.sort((o1, o2)->	o1.compareTo(o2));
		System.out.println(asList);
		
		
		
		
	}

}
