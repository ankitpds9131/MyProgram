package multithreading;

public class Account {

	private Double balance = 2200d;
	
	
	
	public synchronized Double withdraw(Double amount) {
		
		//thread1
		//thread2
		//2500 < 200
		if(amount > balance) {
			throw new RuntimeException("you don't have suffient amount");
		}
		
		for(int i=0;i<10000;i++) {
			
		}
		balance = balance-amount;
		
		
		
		return balance;
	}
	
	 
	
	
	
}
