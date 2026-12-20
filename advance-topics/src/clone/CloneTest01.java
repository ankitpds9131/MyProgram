package clone;

import inheritance.Address;
import inheritance.Employee;

public class CloneTest01 {

	public static void main(String[] args) throws CloneNotSupportedException {

		Address addr = new Address(464774, "Deori");

		Employee emp = new Employee(1, "Rahul", 31, 5000, addr);

		Object clone = emp.clone();
		Employee em2 = (Employee) clone;

		em2.getAddress().setCity("udaipura");
		em2.setAge(42);

		System.out.println(emp);

		System.out.println(em2);

	}
}
