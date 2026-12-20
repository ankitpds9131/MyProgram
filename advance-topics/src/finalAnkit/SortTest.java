package finalAnkit;

import java.util.Comparator;

public class SortTest implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
		int compareTo = o1.compareTo(o2);
		return compareTo;
		
	}

}
