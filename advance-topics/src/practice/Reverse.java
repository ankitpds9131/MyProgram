package practice;

import java.util.Arrays;

public class Reverse {
	public static void main(String[] args) {
		
		String s ="RAJA";
		char[] charArray = s.toCharArray();
		int size = charArray.length-1;
		int last = size;
		char temp ;
		
		for(int i =0 ; i<=charArray.length/2;i++) {
			
			temp = charArray[i];
			charArray[i]=charArray[last];
			charArray[last]= temp;
			last--;
			
			
			
		}
		System.out.println(Arrays.toString(charArray));
	}

}
