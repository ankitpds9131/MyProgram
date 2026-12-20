package practice;

import java.util.Comparator;

public class TestComprator implements Comparator<Workers>{

	@Override
	public int compare(Workers o1, Workers o2) {
		
		return o1.getName().compareTo(o2.getName());
	}

}
