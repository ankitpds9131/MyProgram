package com.sahu.day5;

import java.util.Scanner;

public class TryCatchEx {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Value of x");
		int x = scan.nextInt();
		System.out.println("Enter Value of y");
		int y = scan.nextInt();
		try {
			int c = x / y;
			System.out.println("value of c is " + c);

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

}
