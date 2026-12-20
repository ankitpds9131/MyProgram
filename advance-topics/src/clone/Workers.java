package clone;

import constructor.Field;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Workers implements Cloneable{
	
	private Integer id;
	private String name;
	
	private Field field;
	
	public Object clone() throws CloneNotSupportedException {
	Workers workers1	=(Workers)super.clone();
		Field oldField = workers1.getField();
		Field newField = (Field) oldField.clone();
		workers1.setField(newField);
		return workers1;
		
		
		
		
		
		
		 
	}
	

}
