package exceptionhandling;

public class Myexception extends ClassNotFoundException {
	static {
		System.out.println("this class is not found");
	}

}
