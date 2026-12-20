package practice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Student {
	private String sName;
	private int rollNo;
	
	@Override
	public int hashCode() {
		System.out.println("HashCode Method is called");
		
		return rollNo;
	}
	
	@Override
	public boolean equals(Object obj) {
		System.out.println("Equals Method is called");
		Student s = (Student)obj;
		return  this.rollNo == s.rollNo &&  this.sName.equals(s.getSName());
	}

}
