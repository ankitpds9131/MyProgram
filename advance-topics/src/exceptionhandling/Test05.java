package exceptionhandling;

public class Test05 {
	public static void main(String[] args) {
		
		
		m2();
		m3("Ashish");
		
		try {
			m1();
		} catch (MyCheckedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	
	
	public static void m1() throws MyCheckedException {
		throw new MyCheckedException("Custom Message thrown.");
	}
	
	
	
	public static void m2() throws MyCustomException{
		throw new MyCustomException();
	}
	
	public static void m3(String s) {
		
		
		
	}
	
	
	
	
	

}
