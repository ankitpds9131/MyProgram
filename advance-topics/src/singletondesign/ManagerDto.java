package singletondesign;

public class ManagerDto {
	
	private static ManagerDto INSTANCE;
	
	
	private ManagerDto() {
		
	}
	
	public static ManagerDto m2() {
		if(INSTANCE==null) {
			INSTANCE= new ManagerDto();
		}
		return INSTANCE;
	}

}
