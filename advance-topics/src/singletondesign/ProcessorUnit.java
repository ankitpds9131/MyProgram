package singletondesign;

public class ProcessorUnit {

	private static ProcessorUnit INSTANCE;
	
	private ProcessorUnit() {
		
	}
	
	public static ProcessorUnit getInstance() {
		if(INSTANCE == null) {
			INSTANCE = new ProcessorUnit();
		}
		return INSTANCE;
	}
	
	
	
}
