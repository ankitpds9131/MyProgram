package stringHandling;

public class WordCount {
	public static void main(String[] args) {
		String s = "Hello world";
		char[] charArray = s.toCharArray();
		int length = charArray.length;
		int count=1;
		for(int ch :charArray) {
			if(ch==' ') {
				count++;
			}
		}
		System.out.println(count);
	}

}
