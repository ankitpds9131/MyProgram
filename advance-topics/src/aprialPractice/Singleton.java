package aprialPractice;

import lombok.Data;


public class Singleton {
	

	private static Singleton Instance;
	public static Singleton getObject;
	
	private Singleton(){
		
	}
	
	private static Singleton getObject() {
		if(Instance == null) {
			Instance = new Singleton();
		}
		return Instance;
	}
	
	

}
