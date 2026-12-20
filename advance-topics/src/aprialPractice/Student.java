package aprialPractice;

import lombok.ToString;

@ToString
public class Student{
	private Integer id;
	public Student(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}


	private String name;
	
	
	public Student(Student s){
		this.id=s.id;
		this.name=s.name;
		
	}

}
