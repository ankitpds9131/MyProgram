package aprialPractice;

public class CountWord {
    public static void main(String[] args) {
        
        String s = "Hello world";
        int count = 0;

        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == ' ' && s.charAt(i + 1) != ' ') {
                count++;
            }
        }

       
        System.out.println("Total words in string: " + (count + 1));
    }
}
