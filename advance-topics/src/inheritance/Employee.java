package inheritance;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee implements Cloneable {
	
	private int id;
	private String name;
	private int age;
	private double salary;
	private Address address;
	
	
	@Override
	public Object clone() throws CloneNotSupportedException {
		
		Employee emp = (Employee) super.clone();
		Address addr = (Address)emp.getAddress().clone();
		emp.setAddress(addr);
		
		return emp;
	}
	 
}
