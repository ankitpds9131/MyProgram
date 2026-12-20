package stringBuilder;

public class Test01 {

	
	public static void main(String[] args) {
		
		
		String s = "Ankit"; //1
		
		
		// s 1010
		
		// Ankit
		
		
		System.out.println(s.hashCode());
		
		
		
		
		
		s = s + " ";
		
		//s = 2020
		
		//Ankit 
		
		
		System.out.println(s.hashCode());
		
		
		s = s + "Sahu";
		
		// s = 3030
		
		//Ankit Sahu
		
		System.out.println(s.hashCode());
		
		
		
		String b = "Ankit";
		String c = "Ankit ";
		String d = "Ankit Sahu";
		
		System.out.println(b.hashCode());
		
		System.out.println(c.hashCode());
		
		System.out.println(d.hashCode());
		
		
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Ankit");
		sb.append(" ");
		sb.append("Sahu");
		
		System.out.println(sb.toString());
		
		
		
		
		
	}
	
	
}
