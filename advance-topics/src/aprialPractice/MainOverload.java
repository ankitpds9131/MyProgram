package aprialPractice;

public class MainOverload {
	
	public static void main(String[] args) {
		main("ankit");
		main(10);
		
		
	}
	
	
	public static void main(String name) {
		System.out.println("name is called "+ name);
	}
	
	
	public static void main(Integer a) {
		System.out.println("value is called "+ a);
	}


}
