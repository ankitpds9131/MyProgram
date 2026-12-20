package practice;

import java.util.HashSet;
import java.util.Set;

public class Test08 {
	public static void main(String[] args) {
		
		Student s1 = new Student("Anand",2);
		
		Student s2 = new Student("Rohit",1);
		
		Student s3 = new Student("Rohit",1);
		
		Student s4 = new Student("Rohit",1);
		
		Student s5 = new Student("Rohit",1);
		
		Student s6 = new Student("Rohit",1);
		
		Student s7 = new Student("Rohit",1);
		
		Student s8 = new Student("Rohit",1);
		
		
		

		
		Set<Student> set = new HashSet<>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		System.out.println(set);
		
	}

}
