package singletondesign;

public class Student {

	
	private static Student ashsih;
	
	private Student() {
		
	}
	
	public void m1() {
		System.out.println("Successfully object created");
	}
	
	
	public static Student getObject() {
		
		if(ashsih == null) {
			ashsih = new Student();
			return ashsih;
		} else {
			return ashsih;
		}
		
		
	}
	
}
