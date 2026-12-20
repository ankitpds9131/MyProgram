package com.sahu.day5;

import java.util.Scanner;

public class Swap {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter value of a");
		int a = scan.nextInt();
		System.out.println("Enter value of b");
		int b = scan.nextInt();
		a=a+b;
        b=a-b;
        a=a-b;
				
				
				
		System.out.println("value of a is " + a);
		System.out.println("value of b is " + b);

	}

}
