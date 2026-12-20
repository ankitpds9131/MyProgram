package mayy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EmpTest {
	public static void main(String[] args) {

		Employee emp1 = new Employee("ram", 20000);
		Employee emp2 = new Employee("ram", 45000);
		Employee emp3 = new Employee("ram", 70000);
		Employee emp4 = new Employee("ram", 50000);
		Employee emp5 = new Employee("ram", 10000);
		Employee emp6 = new Employee("ram", 6000);

		List<Employee> asList = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6);
		List<Employee> collect = asList.stream().sorted((a,b)->a.getSalary().compareTo(b.getSalary())).collect(Collectors.toList());
		System.out.println(collect);
	}

}
