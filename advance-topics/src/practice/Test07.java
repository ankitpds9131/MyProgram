package practice;

import inheritance.Person;
import list.Manager;

public class Test07 {

	
	//Test.main()
	
	public static void main(String[] args) {
		
		Manager manager1 = new Manager(1, "Sumit");//25
		Manager manager2 = new Manager(manager1);
		System.out.println(manager2);

		
		
	}
}
