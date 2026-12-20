package clone;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StremePractice {
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(1,2,3,4,5,6,5,5,6);
		List<Integer> collect = asList.stream().distinct().collect(Collectors.toList());
		System.out.println(collect);
		
		List<String> asList2 = Arrays.asList("ram","shyam","sita");
		List<String> collect2 = asList2.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println(collect2);
		
		List<Integer> asList3 = Arrays.asList(60,10,20,100);
		List<Integer> collect3 = asList3.stream().sorted().collect(Collectors.toList());
		System.out.println(collect3);
		
		List<Integer> asList4 = Arrays.asList(60,10,20,100);
		List<Integer> collect4 = asList4.stream().skip(2).collect(Collectors.toList());
		System.out.println(collect4);
		
		List<Integer> asList5 = Arrays.asList(1,2,3,4,5);
		long count = asList5.stream().count();
		System.out.println(count);
		
		List<Integer> asList6 = Arrays.asList(1,2,3,4,5);
		Integer reduce = asList6.stream().reduce(0,Integer::sum);
		System.out.println(reduce);
		
		
		

	}

}
