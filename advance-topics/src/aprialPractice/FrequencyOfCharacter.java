package aprialPractice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FrequencyOfCharacter {
	public static void main(String[] args) {
		String s="programming";
		IntStream chars = s.chars();
		
		Map<Character, Long> collect = chars.mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x, Collectors.counting()));
		System.out.println(collect);
		
	}	
	
	
	
	
}
