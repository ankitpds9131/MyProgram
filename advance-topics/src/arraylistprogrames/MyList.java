package arraylistprogrames;

public class MyList {

	private int currentCapacity = 5;

	private int arr[] = new int[5];

	private int pointer = 0;

	public void add(Integer num) {

		if (pointer == currentCapacity - 1) {
			increaseSize();
		}

		arr[pointer] = num;
		pointer = pointer + 1;
	}

	private void increaseSize() {

		currentCapacity = (int) (currentCapacity * 2);
		int[] newArray = new int[currentCapacity];
		int i = 0;
		for (int value : arr) {
			newArray[i++] = value;
		}
		arr = newArray;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < pointer; i++) {
			sb.append(" " + arr[i]);
		}
		return sb.toString();
	}

	public boolean delete(Integer number) {

		boolean isDeleted = false;

		for (int i = 0; i < pointer; i++) {
			if (arr[i] == number) {
				for (int j = i; j < pointer; j++) {
					arr[j] = arr[j + 1];
				}
				pointer = pointer - 1;
				isDeleted = true;
			}
		}

		return isDeleted;

	}
	
	public void add(int index, int num) {
		for(int i=pointer;i>=index;i--) {
			arr[i+1] = arr[i];
		}
		arr[index] = num;
		
		pointer++;
	}

}
