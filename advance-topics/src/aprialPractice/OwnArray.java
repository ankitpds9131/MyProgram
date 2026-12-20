package aprialPractice;

import java.util.Arrays;

import lombok.ToString;

public class OwnArray {
	
		
		private int size = 0;
		private int currentPosition =0;
		private int arr[] = new int[10];
		
		
		public void add(int num) {
			if (currentPosition == arr.length-1) {
				updateSize();
			}
			arr[currentPosition]=num;
			currentPosition++;
		}


		private void updateSize() {
			size = size*2;
			int newArr[]= new int[size];
			for(int i=0;i<arr.length;i++) {
				newArr[i]=arr[i];
			}
			arr= newArr;
			
		}
		@Override
		public String toString() {
			return Arrays.toString(arr);
		}
	

}
