package exceptionhandling;

public class CarFactory {
	
	public static void m1() {
		System.out.println("m1 is called");
		
		m2();
	}
	
	public static void m2() {
		System.out.println("m2 is called");
	}

}
