package mayhalfpractice;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Student implements Comparable<Student> {
	private String name;
	private int id;
	@Override
	public int compareTo(Student o) {
		
		return Integer.compare(this.id, o.id);
	}

}
