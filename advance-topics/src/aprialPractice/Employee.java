package aprialPractice;

public class Employee {
	
	private static Employee INSTANCE; 
	
	
	private Employee() {
		
	}
	

	
	public static Employee getObject() {
		if(INSTANCE==null) {
			INSTANCE = new Employee();
		}
		return INSTANCE;
		
	}
	

}
