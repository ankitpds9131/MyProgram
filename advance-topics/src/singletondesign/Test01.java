package singletondesign;

public class Test01 {

	
	public static void main(String[] args) {
		
		Student object = Student.getObject();
		
		object.m1();
	}
}
