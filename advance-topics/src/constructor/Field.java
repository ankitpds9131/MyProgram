package constructor;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Field implements Cloneable {
	private String city;
	private String town;
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
