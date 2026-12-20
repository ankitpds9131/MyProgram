package finalAnkit;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestComprator {
	public static void main(String[] args) {
	List<Integer> asList = Arrays.asList(2,3,1,3,6,7,5);
	SortTest s = new SortTest();
	List<Integer> collect = asList.stream().sorted(new SortTest()).collect(Collectors.toList());
	System.out.println(collect);
	}

}
