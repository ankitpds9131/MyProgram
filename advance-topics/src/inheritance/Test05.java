package inheritance;

public class Test05 {
	public static void main(String[] args) {
		Address address = new Address(464774, "Bhopal");
		Employee e1 = new Employee(1, "Ankit", 18, 300.00,address);
		System.out.println(e1);
		
	}

}
