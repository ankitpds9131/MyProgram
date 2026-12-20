package aprialPractice;

import javax.management.InstanceAlreadyExistsException;

public class SingletonPractice {
	
	private static SingletonPractice Instance;
	
	private SingletonPractice(){
		
	}
	
	private static SingletonPractice getInstance() {
		if(Instance == null) {
			Instance = new SingletonPractice();
		}
		return Instance;
	}
	
	

}
