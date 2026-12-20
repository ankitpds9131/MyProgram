
package november2026;

public class Palindrome {

    public static void main(String[] args) {

        int number = 121;

        palindrome(number);
    }

    public static void palindrome(int number) {

        int originalNumber = number;
        int result = 0;

        while (number != 0) {

            int x = number % 10;

            result = result * 10 + x;

            number = number / 10;
        }

        if (originalNumber == result) {
            System.out.println("Given number is palindrome");
        } else {
            System.out.println("Given number is not palindrome");
        }
    }
}
