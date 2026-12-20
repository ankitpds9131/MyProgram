package aprialPractice;

public class RemoveSapceString {
	public static void main(String[] args) {
		
		String s = "Hello world";
		char[] charArray = s.toCharArray();
		StringBuilder result = new StringBuilder();
		
		for (char c: charArray) {
			if( c !=' ') {
				result.append(c);
				
			}
			
		}
		System.out.println("Remove spaces "+result);
	}

}
