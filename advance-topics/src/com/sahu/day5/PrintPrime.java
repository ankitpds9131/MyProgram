package com.sahu.day5;

public class PrintPrime {
	public static void main(String[] args) {
		int count = 0;

		System.out.println("Prime numbers between 1 and 100 are:");

		for (int i = 2; i <= 100; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
				count++;
			}
		}

		System.out.println("\n\nTotal Prime Numbers between 1 and 100: " + count);
	}
}
