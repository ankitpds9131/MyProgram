package exceptionhandling;

public class EmployeeService  {

	
	public static void main(String[] args) {
		m1();
	}
	
	public static void m1() {
		//perform few operation
		
		//need to call another method
		m2();
		
		
	}

	private static void m2() throws MyCustomException {
		
		try {
			Class<?> forName = Class.forName("logical.Array1");
		} catch (ClassNotFoundException c) {
			c.printStackTrace();
		}
		
		
	}
	
	
}
