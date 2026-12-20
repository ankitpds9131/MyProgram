package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test05 {
	public static void main(String[] args) {
		Person p1 = new Person("Ram", "Sahu", "Male", "MP", 464774);
		Person p2 = new Person("Ram", "Lodhi", "Male", "MP", 464774);
		Person p3 = new Person("Sita", "Sahu", "Female", "MP", 464776);
		Person p4 = new Person("Sohan", "Singh", "Male", "MP", 464776);
		Person p5 = new Person("Smith", "Johnson", "Male", "UP", 464777);
		Person p6 = new Person("Andrew", "Smith", "Female", "CH", 464777);
		Person p7 = new Person("Brandon", "Michale", "Male", "UP", 464778);
		Person p8 = new Person("Terver", "Johnson", "Male", "CH", 464778);
		Person p9 = new Person("Eamily", "Workfow", "Female", "UK", 464774);
		Person p10 = new Person("Satish", "Ray", "Male", "UK", 464774);
		
		Mcomprator m = new Mcomprator();
		List<Person> asList = Arrays.asList(p1,p2,p3,p4,p5,p6,p7,p8,p9,p10);
		Map<String, Map<Integer, Long>> collect = asList.stream().collect(Collectors.groupingBy(x->x.getState(), Collectors.groupingBy(x->x.getPinCode(), Collectors.counting())));
		System.out.println(collect);
	}

}
