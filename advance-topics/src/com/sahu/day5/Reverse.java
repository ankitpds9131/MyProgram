package com.sahu.day5;

import java.util.Arrays;

public class Reverse {
	
	
	public static void main(String[] args) {
		
		System.out.println(reverseString("mar"));
	}
	
	

	public static String reverseString(String str) {
		char[] charArray = str.toCharArray();
		int last = charArray.length - 1;
		for (int i = 0; i < charArray.length / 2; i++) {
			swap(charArray, i, last--);
		}
		return Arrays.toString(charArray);

	}

	public static void swap(char[] arr, int a, int b) {
		char temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
	}
}
