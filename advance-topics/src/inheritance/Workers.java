package inheritance;

import lombok.Data;
import lombok.ToString;

@ToString
public final class Workers {
	private final Integer id;
	private String name;
	
	public Workers(Integer id,String name) {
		this.id=id;
		this.name=name;
	}
	
	
	

}
