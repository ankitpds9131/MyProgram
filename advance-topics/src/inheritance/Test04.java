package inheritance;

public class Test04 {

	
	public static void main(String[] args) {
		
		
		Employee1 emp1 = new Employee1(1, "Raja");
		
		
		
		
		
		//this 2020                    1010
		Employee1 emp2 = new Employee1(emp1);
		
		
		

		System.out.println(emp1);
		
		System.out.println(emp2);
		
	}
	
}
