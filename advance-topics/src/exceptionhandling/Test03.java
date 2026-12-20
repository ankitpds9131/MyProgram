package exceptionhandling;

public class Test03 {
	public static void main(String[] args) {
		
		try {
			Class<?> forName = Class.forName("exceptionhandling.CarFactory");
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		
	}

}
