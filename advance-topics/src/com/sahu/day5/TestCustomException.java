package com.sahu.day5;

public class TestCustomException {
	public static void main(String[] args) {

		Employee e1 = new Employee(19);
		if (e1.getAge() <= 18) {
			throw new MyException("age is less than 18  " + "current age is "+e1.getAge());

		}
		System.out.println(e1.getAge());

	}

}
