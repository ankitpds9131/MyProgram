package list;

public class Manager {
	
	
	public Manager(Manager manager) {
		this(manager.getId(),manager.getName());
	}
	
	private int id;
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
	public Manager(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	private String name;
	@Override
	public String toString() {
		return "Manager [id=" + id + ", name=" + name + "]";
	}

}
