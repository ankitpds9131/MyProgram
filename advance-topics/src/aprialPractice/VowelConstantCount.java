package aprialPractice;

public class VowelConstantCount {
	public static void main(String[] args) {
		String s = "ram";
		int vowelCount = 0;
		int constantCount = 0;
		for (int i = 0; i < s.length(); i++) {
			char charAt = s.charAt(i);

			if (charAt == 'a' || charAt == 'e' || charAt == 'i' || charAt == 'o' || charAt == 'u') {
				vowelCount++;
			} else {
				constantCount++;
			}
		}
		System.out.println("vowel is "+vowelCount);
		System.out.println("constant is "+constantCount);

	} 

}
