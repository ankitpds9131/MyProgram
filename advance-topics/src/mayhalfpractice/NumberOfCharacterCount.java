package mayhalfpractice;

import java.util.HashMap;
import java.util.Map;

public class NumberOfCharacterCount {

	// Map<Character, Long> map

	// h 1 e 1 l 1

	// map.get(l);
	// 1++ 2
	// map.put(l,2);

	public static void main(String[] args) {

		String str = "helloh";
		Map<Character, Long> map = new HashMap<>();
		char[] charArray = str.toCharArray();

		for (Character ch : charArray) {
			if (map.containsKey(ch)) {
				Long long1 = map.get(ch);
				long1++;
				map.put(ch, long1);

			} else {
				map.put(ch, 1l);
			}

		}
		System.out.println(map);

	}

}
