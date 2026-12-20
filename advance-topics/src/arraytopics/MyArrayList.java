package arraytopics;

import java.util.Arrays;

public class MyArrayList {

	
	private int size = 10;
	
	private int[] arr = new int[10];
	
	private int currentPosition = 0;
	
	
	public void add(int num) {
		
		if(currentPosition == arr.length-1) {
			updateArraySize();
		}
		
		arr[currentPosition] = num;
		
		//currentPosition = currentPosition + 1;
		//currentPosition++;

		currentPosition += 1;
	}
	
	
	private void updateArraySize() {
		size = size * 2;
		
		int[] newArray = new int[size];
		for(int i=0;i<arr.length;i++) {
			newArray[i] = arr[i];
		}
		arr = newArray;
		
	}


	@Override
	public String toString() {
		return Arrays.toString(arr);
	}
	
	
}
