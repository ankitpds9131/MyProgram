package stringHandling;

public class CountP {
    public static void main(String[] args) {
        String s = "Ram is Honest";
        int count = 1; // Start from 1 assuming at least one word

        for (int i = 0; i < s.length() - 1; i++) { // Prevent out-of-bounds access
            char c = s.charAt(i);
            char d = s.charAt(i + 1);

            if (c == ' ' && d != ' ') {
                count++;
            }
        }

        System.out.println("Word count: " + count);
    }
}
