package constructorProject;

public class Test01 {
	public static void main(String[] args) {
		
		Writer w1 = new Writer("jai shree ram", 5000.00);
		Writer w2 = new Writer(w1);
		System.out.println(w1);
		System.out.println(w2);
	}

}
