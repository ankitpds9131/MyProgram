package aprialPractice;

public class CopyConstructorTest {
	public static void main(String[] args) {
		Student s1 = new Student(1, "shivay");
		Student s2 = new Student(s1);
		System.out.println(s1);
	}

}
