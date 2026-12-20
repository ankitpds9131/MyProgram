package aprialPractice;

public class TestMethodHiding {
	public static void main(String[] args) {
		Parent p1 = new Parent();
		Parent p2 = new Child();
		p1.show();
		p2.show();
		
		Child c1 = new  Child();
		c1.show();
	}

}
