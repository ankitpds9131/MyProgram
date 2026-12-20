package exceptionhandling;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class InsufficientFundException extends RuntimeException{

	private String message;
	
	
}
