package list;

import java.util.Arrays;

public class MyArrayList {
	int capicity=5;
	
	int []arr = new int [capicity];
	int pointer =0;
	public void add(int x) {
		
		if(pointer==capicity) {
			updateCapicity();
		}
		
		arr[pointer++]=x;
		
	}
	private void updateCapicity() {
		
		//arr = 1010
		//newArray = 2020
		capicity = capicity*2;
		int[] newArray = new int[capicity];
		
		for(int i=0;i<pointer;i++) {
			newArray[i] = arr[i];
		}
		
		arr = newArray;
		
	}
	@Override
	public String toString() {
		
		return Arrays.toString(arr);
				
	}

}
