package com.sahu.day5;

import java.util.function.Predicate;

public class PrimeCheck {
	public static void main(String[] args) {
		
		Predicate<Integer> num =x->x%2==0;
		System.out.println(num+"num is even");
	}

}
