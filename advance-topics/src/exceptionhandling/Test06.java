package exceptionhandling;

public class Test06 {

	
	public static void main(String[] args) {
		BankAccount acct = new BankAccount(500);
		
		String deposit = acct.deposit(200);
		
		System.out.println(deposit);
		
		
		String withdraw = acct.withdraw(1000);
		System.out.println(withdraw);
		
	}
	
}
