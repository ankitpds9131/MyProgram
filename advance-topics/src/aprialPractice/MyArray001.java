package aprialPractice;

public class MyArray001 {
	private int size=10;
	int arr[]= new int [size];
	
	private int currentPosition=0;
	
	public void add(int num) {
		if (currentPosition == arr.length-1) {
			updateSize();
		}
		arr[currentPosition]=num;
	}
	
	private void updateSize() {
		size = size*2;
		int newArr[]= new int[size];
		for(int i=0;i<arr.length;i++) {
			newArr[i]= arr[i];
			
		}
		arr = newArr;
		
		
		
	}

}
