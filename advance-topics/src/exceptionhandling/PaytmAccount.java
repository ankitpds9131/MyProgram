package exceptionhandling;

public class PaytmAccount {
	private Double balance;
	
	
	public PaytmAccount(Double balance) {
		this.balance= balance;
	}
	
	public String withDraw(Double ammount) {
		if (this.balance<ammount) {
			throw new InsufficientMoney("you have no money");
		}
		balance = balance - ammount;
		return "money withdraw successsfully";
		
	}
	
	public String deposit(Double ammount) {
		balance = balance+ammount;
		return "ammount deposit successfully";
	}

}
