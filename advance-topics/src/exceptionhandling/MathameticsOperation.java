package exceptionhandling;

public class MathameticsOperation {
	
	private double balance;
	
	public  MathameticsOperation (double ammount) {
		this.balance= balance;
	}
	
	public String add(Double ammount) {
		if(balance< ammount) {
			throw new ValueNotFoundException("no add value found");
		}
		return "balance add successfully";
		
	}

}
