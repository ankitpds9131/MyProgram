package inheritance;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class Person {

	//private public protected
	private int eye;
	protected int nose;
	
	
	public int getEye() {
		return eye;
	}
	
}
