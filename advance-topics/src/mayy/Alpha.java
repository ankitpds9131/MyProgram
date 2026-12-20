package mayy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import constructor.Main;

public class Alpha {
	public static void main(String[] args) {
		List<String> asList = Arrays.asList("f","g","h","a","b");
		List<String> collect = asList.stream().sorted().collect(Collectors.toList());
		System.out.println(collect);
	}

}
