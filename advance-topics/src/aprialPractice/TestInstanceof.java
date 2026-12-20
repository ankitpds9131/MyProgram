package aprialPractice;

public class TestInstanceof {
	public static void main(String[] args) {
		
		Animal pet = new Cat();
		
		if (pet instanceof Dog) {
			System.out.println("Dog is animal");
		}else if(pet instanceof Cat) {
			System.out.println("Cat is animal");
		}
				
		
	}

}
