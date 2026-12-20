package exceptionhandling;

public class Test07 {
	public static void main(String[] args) {
		PaytmAccount p = new PaytmAccount(500.00);
		
		String deposit = p.deposit(200.00);
		System.out.println(deposit);
		
		String withDraw = p.withDraw(1000.00);
		System.out.println(withDraw);
	}

}
