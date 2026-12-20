package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test01 {
	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Araman", "Manager");
		Employee e2 = new Employee(2, "Aanad", "Salseman");
		Employee e3 = new Employee(3, "Bablu", "Salseman");
		Employee e4 = new Employee(4, "Banten", "Manager");
		Employee e5 = new Employee(5, "chandu", "Clerk");
		Employee e6 = new Employee(6, "Araman", "Manager");
		Employee e7 = new Employee(7, "Aanad", "Salseman");
		Employee e8 = new Employee(8, "Bablu", "Salseman");
		Employee e9 = new Employee(9, "Banten", "Manager");
		Employee e10 = new Employee(10, "chandu", "Clerk");
		
		
		List<Employee> asList = Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8,e9,e10);
		Map<Integer, String> collect = asList.stream().collect(Collectors.toMap(x->x.getId(), x->x.getName()));
		System.out.println(collect);

		
		
	}

}
