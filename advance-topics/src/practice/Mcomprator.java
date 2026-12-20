package practice;

import java.util.Comparator;

public class Mcomprator implements Comparator<Person>{

	@Override
	public int compare(Person p1, Person p2) {
	int x = p2.getFirstName().compareTo(p1.getFirstName());
	           
		if(x==0) {
			x = p2.getLastName().compareTo(p1.getLastName());
		}
		return x;
	}

	
}
