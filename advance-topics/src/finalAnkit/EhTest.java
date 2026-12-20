package finalAnkit;

import java.util.HashSet;
import java.util.Set;

public class EhTest {
	public static void main(String[] args) {
		Student s1 = new Student(1, "Ram");
		Student s2 = new Student(2 , "Ram");
		
		Set<Student> set = new HashSet<>();
	      set.add(s1);
		  set.add(s2);
		
		System.out.println(set);
		
		
		System.out.println(s1.equals(s2));
	}

}
