package aprialPractice;

import java.util.Arrays;
import java.util.Scanner;

public class W {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Enter the size of the array");
		
		int size = scan.nextInt();
		
		int arr[] = new int [size];
		
		 arr[0]=1;
		 arr[1]=2;
		 arr[2]=3;
		 arr[3]=4;
		 arr[4]=5;
		 
		 System.out.println(arr[4]);
		 
		
		
		size= size*2;
		
		int newArr[] = new int[size];
		
		for(int i =0;i<arr.length;i++) {
			newArr[i]= arr[i];
		}
		
		arr=newArr;
		
		arr[5]=6;
		arr[6]=7;
		System.out.println(arr[6]);
		
		

	
		
		
		
		
		
	}

}
