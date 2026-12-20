package functional;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rto implements Cloneable {
	private String stateName;
	private String distName;
	private Vehicle vehicle;
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		Object cloned = (Rto)super.clone();
	    String vehicleType = vehicle.getVehicleType();
		vehicle.setVehicleType(vehicleType);
		return cloned;
	}
	

}
