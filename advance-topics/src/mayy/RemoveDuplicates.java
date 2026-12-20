package mayy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(1, 2, 3, 1, 2, 3);
		Set<Integer> set = new HashSet<>();
		for (int num : asList) {
			set.add(num);
		}
		System.out.println(set);

	}

}
