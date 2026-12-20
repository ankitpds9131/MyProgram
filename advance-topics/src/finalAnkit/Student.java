package finalAnkit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
	
	private int sId;
	private String sName;
	
	
	public boolean equals(Object obj) {
		Student s= (Student)obj;
		System.out.println("Equals is called");
		boolean equals = this.sName.equals(s.sName);
		return equals;
	}
	
	@Override
	public int hashCode() {
		System.out.println("Hash code method is call");
		return this.getSId();
		
	}

}



  
