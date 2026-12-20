package singletondesign;

public class Test02 {
	public static void main(String[] args) {
		Boys object = Boys.getObject();
		object.m1();
		
		Employee m4 = Employee.m4();
		m4.m1();
	}

}
