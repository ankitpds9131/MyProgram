package com.sahu.day5;

import java.util.Scanner;

public class EnumExample {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Day today = Day.MONDAY;
	

		switch (today) {
		case MONDAY:
			System.out.println(" is WORKING DAY");
 
			break;

		case SUNDAY:
			System.out.println("sunday is holiday");

			break;
		default:
			System.out.println("Working day");
			break;
		}
	}

}
