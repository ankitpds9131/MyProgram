package arraytopics;

import java.util.Arrays;

public class Test01 {

	public static void main(String[] args) {

		//arr = 1010
		//arr2 = 2020
		
		//arr = arr2;
		//arr = 2020
		
		int[] arr = new int[3];

		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		
		
		int[] arr2 = new int[6];
		
		
		arr2[0] = arr[0];
		arr2[1] = arr[1];
		arr2[2] = arr[2];
		                    
		
		arr = arr2;
		
		
		arr[3] = 4;
		
		arr[4] = 5;
		
		arr[5] = 6;
		
		
		
		
		int[] arr3 = new int[12];
		
		
		for(int i=0;i<arr.length;i++) {
			arr3[i] = arr[i];
		}
		
		arr = arr3;
		arr[6] = 7;
		
		System.out.println(Arrays.toString(arr));


	}

}
