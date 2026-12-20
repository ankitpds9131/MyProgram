package multithreading;

public class Test01 {

	public static void main(String[] args) {
		
		Account acct1 = new Account();
		
		Thread atm = new Thread(()->{
			Double withdraw = acct1.withdraw(2100d);
			System.out.println("Balance Amount Via ATM : "+withdraw);

			
		});
		
		
		Thread upi = new Thread(()->{
			Double withdraw = acct1.withdraw(2100d);
			System.out.println("Balance Amount Via UPI : "+withdraw);
		});
		
		atm.start();
		upi.start();
		
	}
	
	
}
