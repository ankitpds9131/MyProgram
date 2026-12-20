package com.sahu.day5;

public class FinallyTest {

	public static void main(String[] args) {

		int x = 10;
		;
		int y = 0;

		int c;

		try {
			c = x / y;
			System.out.println("result of c is " + c);
		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			System.out.println("hello this is finally");
		}

	}

}
