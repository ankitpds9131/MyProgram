package mayhalfpractice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test02 {
	public static void main(String[] args) {
		Student s1 = new Student("Ram", 5);
		Student s2 = new Student("Ram", 4);
		Student s3 = new Student("Ram", 3);
		
		List<Student> asList = Arrays.asList(s1,s2,s3);
		Collections.sort(asList);
		System.out.println(asList);
	}


}
