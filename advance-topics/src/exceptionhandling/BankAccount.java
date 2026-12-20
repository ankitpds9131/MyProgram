package exceptionhandling;

public class BankAccount {

	private double balance;
	
	
	
	
	
	
	public BankAccount(double balance) {
		this.balance = balance;
	}
	
	
	public String withdraw(double amount) {
		
		if(this.balance < amount) {
			throw new InsufficientFundException("Insufficient fund current balance is : "+this.balance);
		}
		
		
		balance = balance - amount;
		
		return "money withdraw successfully current balance is "+this.balance;
		
	}
	
	public String deposit(double amount ) {
		
		balance = balance + amount ;
		
		return "money deposit successfully current balance is : "+this.balance;
	}
	
	
	
}
