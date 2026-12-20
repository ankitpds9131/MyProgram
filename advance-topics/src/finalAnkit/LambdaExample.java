package finalAnkit;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LambdaExample {
	public static void main(String[] args) {

		List<String> asList = Arrays.asList("Ram", "Ankit", "Sita", "Gita", "Aman", "Gopal");
		List<String> collect = asList.stream().filter(x -> x.startsWith("A")).map((x) -> x.toUpperCase())
				.collect(Collectors.toList());
		System.out.println(collect);
		
		
		
		String s ="Hello World";
		String str = s.replace(" ", "");
		IntStream chars = str.chars();
		Map<Character, Long> collect2 = chars.mapToObj(ch->(char)ch).collect(Collectors.groupingBy(ch->ch, Collectors.counting()));
		System.out.println(collect2);

	}
}