package functional;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test02 {
	public static void main(String[] args) {
		String str ="Ankkkiiit Ashiiish";
		IntStream chars = str.chars();
		Map<Character, Long> collect = chars.mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(collect);
	}

}
