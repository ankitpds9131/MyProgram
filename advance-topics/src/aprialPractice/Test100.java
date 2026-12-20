package aprialPractice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test100 {
	public static void main(String[] args) {
		MyArraylist1 ml = new MyArraylist1();
		ml.add(10);
		System.out.println(ml);
		
		
		String s= "RajaRam";
		IntStream chars = s.chars();
		Stream<Character> mapToObj = chars.mapToObj(x->(char)x);
		Map<Character, Long> collect = mapToObj.collect(Collectors.groupingBy(x->x, Collectors.counting()));
		System.out.println(collect);
		
		
		
		
		
	}
}
