package aprialPractice;

import java.util.HashSet;
import java.util.Set;

public class SetPro {
	public static void main(String[] args) {

		Set<Integer> set = new HashSet<>();
		set.add(1);
		set.add(2);
		set.add(3);
		int num = 2;
		for (int n : set) {

		}
		if (set.contains(num)) {
			System.out.println("Set have alredy value");

		} else {
			System.out.println("Set dosent have value");

		}
	}

}
