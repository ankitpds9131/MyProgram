package multithreading;

public class Test02 {
	public static void main(String[] args) {
		
		Accounts acc1 = new Accounts();
		
		Thread atm = new Thread(()->{
			double withdraw = acc1.withdraw(4900d);
			System.out.println("atm balance ammount   " +withdraw);
		});
		
		Thread upi = new Thread(()->{
			double withdraw = acc1.withdraw(4900d);
			System.out.println("upi balance ammount  " +withdraw);
		});
		
		atm.start();
		upi.start();
	}

}
