package mayhalfpractice;

import java.util.Comparator;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Employee  implements Comparator<Employee>{
	private String name;
	private Integer salary;
	@Override
	public int compare(Employee o1, Employee o2) {
		
		return o1.getSalary().compareTo(o2.getSalary());
	}

}
