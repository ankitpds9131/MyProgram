package exceptionhandling;

import lombok.Getter;

@Getter
public class MyCheckedException extends Exception{

	
	private static final long serialVersionUID = 3492968755471250464L;
	
	private String message;
	
	
	
	public MyCheckedException(String message) {
		this.message = message;
	}
	
	public MyCheckedException() {
		
	}

	
	
}
