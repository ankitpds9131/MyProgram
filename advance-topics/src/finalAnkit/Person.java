package finalAnkit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person implements Cloneable{
	private String name;
	private long contactNo;
	private Address address;
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		Object cloned = (Person)super.clone();
		Address newAddress = (Address)address.clone();
		newAddress.setCity(name);
		return cloned;
	}
	

}
