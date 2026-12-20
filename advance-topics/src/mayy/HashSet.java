package mayy;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class HashSet {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number");
		int number = scan.nextInt();

		List<Integer> asList = Arrays.asList(1, 2, 3, 4, 5, 6);
		java.util.HashSet<Integer> set = new java.util.HashSet<>();
		for (int num : asList) {
			set.add(num);

		}
		if (set.contains(number)) {
			System.out.println("set have alredy same value");
		} else {
			System.out.println("set doesnt have given specific value");
		}

	}

}
