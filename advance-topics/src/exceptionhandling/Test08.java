package exceptionhandling;

public class Test08 {
	public static void main(String[] args) {
		MathameticsOperation m = new MathameticsOperation(500.00);
		String string = m.add(700.00);
		System.out.println(string);
	}

}
