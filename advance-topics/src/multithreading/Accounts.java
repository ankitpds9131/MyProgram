package multithreading;

public class Accounts {
	
	private double balance =5000d;
	
	public synchronized double withdraw(double ammount) {
		if(ammount>balance) {
			throw new RuntimeException("you have insufficient balance in your account");
		}
		balance =balance-ammount;
		return balance;
		
	}

}
