package aprialPractice;

import lombok.ToString;

@ToString
public class MyArraylist1 {

	
	
	int arr[] = new int[10];

	private int index = 0;

	public void add(int num) {
		if (index == arr.length - 1) {
			m1();
		}
		arr[index] = num;
		index++;
	}

	private void m1() {
		
		int ankit = arr.length;
		
		int newArr[] = new int[20];

		for (int i = 0; i < arr.length; i++) {
			newArr[i] = arr[i];
		}
		arr = newArr;
	}

}
