package november2026;

import java.util.Arrays;

public class ReverseString {

	public static void main(String[] args) {
		String s= "shyam";
		String reverseString = reverseString(s);
		System.out.println(reverseString);

	}

	public static void swap(char[] arr, int a, int b) {
		char temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;

	}
	
	public static String reverseString(String str) {
		
		char[] charArray = str.toCharArray();
		int last =charArray.length-1;
		for(int i=0;i<charArray.length/2;i++) {
			swap(charArray, last--, i);
		}
		return new String(charArray);
	}
}
