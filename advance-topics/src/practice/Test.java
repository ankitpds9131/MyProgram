package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Test {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = scan.nextInt();
		if(num%2==0) {
			System.out.println("num is even");
		}else {
			System.out.println("num is odd");
		}
		
		List<Integer> asList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<Integer> collect = asList.stream().filter(x->x%2==0).collect(Collectors.toList());
		System.out.println(collect);
		
	}

}
