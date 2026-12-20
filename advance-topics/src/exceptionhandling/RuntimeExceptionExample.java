package exceptionhandling;

public class RuntimeExceptionExample {
	
	public static void main(String[] args) {
		String str =null;
		try {
			int length = str.length();
		} catch (NullPointerException n) {
			n.printStackTrace();
			System.out.println("Null pointer exception");
			
		}
	}

}
