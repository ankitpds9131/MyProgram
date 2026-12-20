package com.sahu.day5;

import java.util.Scanner;

public class Febo {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Enter any number");
		int num = scan.nextInt();
		int a = 0;
		int b = 1;

		int c = 0;
		for (int i = 0; i < num; i++) {
			System.out.print(a + " ");
			int next = a + b;

			a = b;
			b = next;

		}

	}

}
