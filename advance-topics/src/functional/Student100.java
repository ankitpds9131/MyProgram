package functional;

import lombok.Data;

@Data
public class Student100 {
	
	private int id;
	private String name;
	public Student100(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	Student100(Student100 obj){
		this.id=obj.id;
		this.name=obj.name;
	}
	
	public static void main(String[] args) {
		Student100 s1 = new Student100(1, "Ram");
		Student100 s2 = new Student100(s1);
		System.out.println(s1);
		System.out.println(s2);
	}
	

}
