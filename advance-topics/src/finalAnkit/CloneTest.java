package finalAnkit;

public class CloneTest {
	public static void main(String[] args) throws CloneNotSupportedException {
		Address add = new Address("Bhopal", 464774);
				
		Person p1 = new Person("Ram", 9993, add);
		Person p2 = (Person)p1.clone();
		
		System.out.println(p1);
		System.out.println(p2);
		
		p2.getAddress().setCity("Deori");
		System.out.println(p2);
	
	}
}
