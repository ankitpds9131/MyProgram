package singletondesign;

public class Employee {

	private static Employee emp;

	private Employee() {

	}

	public static Employee m4() {
		if (emp == null) {
			emp = new Employee();
		}
		return emp;

	}

	public void m1() {
		System.out.println("m1 method is called");
	}

}
