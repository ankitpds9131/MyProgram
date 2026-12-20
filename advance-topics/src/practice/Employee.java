package practice;

public class Employee {
	private int id;
	public Employee(int id, String name, String post) {
		super();
		this.id = id;
		this.name = name;
		this.post = post;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPost() {
		return post;
	}
	public void setPost(String post) {
		this.post = post;
	}
	private String name;
	private String post;
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", post=" + post + "]";
	}

}
