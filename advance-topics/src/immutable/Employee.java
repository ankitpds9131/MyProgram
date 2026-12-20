package immutable;

public class Employee {

	private final String name;
	private final Integer id;

	public Employee(String name, Integer id) {
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}
	
	public Integer getId() {
		return id;
	}

}
//once created we cant modified the state of the object
