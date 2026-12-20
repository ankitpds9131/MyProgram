package com.sahu.day5;

import java.util.Scanner;

public class PrimeBy {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a numbe for checking prime ");
		int num = scan.nextInt();
		boolean isPrime = true;
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				isPrime = false;
			}
		}
		System.out.println(isPrime ? "Number is prime" : "Number is not prime");
	}

}
