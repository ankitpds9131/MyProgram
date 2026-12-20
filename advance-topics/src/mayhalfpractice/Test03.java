package mayhalfpractice;

import java.util.Arrays;
import java.util.List;

public class Test03 {
	public static void main(String[] args) {
		Employee emp1 = new Employee("Ram", 2000);
		Employee emp2 = new Employee("Ram", 200);
		Employee emp3 = new Employee("Ram", 1000);

		List<Employee> asList = Arrays.asList(emp1, emp2, emp3);
		asList.sort((a, b) -> a.getSalary().compareTo(b.getSalary()));
		System.out.println(asList);
	}

}
