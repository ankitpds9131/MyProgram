package november2026;

public class ReverseNumber {

	public static void main(String[] args) {
		
		int num =123;
		int reverseNumber = reverseNumber(num);
		System.out.println(reverseNumber);

	}

	public static int reverseNumber(int num) {
		int result = 0;
		while (num != 0) {
			int x = num % 10;// 123
			result = result * 10 + x;
			num = num / 10;

		}

		return result;

	}

}
