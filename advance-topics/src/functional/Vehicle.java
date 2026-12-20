package functional;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle implements Cloneable {
	private String vehicleNumber;
	private String vehicleType;
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		return super.clone();
	}

}
