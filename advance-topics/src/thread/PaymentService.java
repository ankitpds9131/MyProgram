package thread;

import java.util.UUID;

public class PaymentService {

	
	public String generateBillNumber() {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String name = Thread.currentThread().getName();
		System.out.println(name);
		
		UUID randomUUID = UUID.randomUUID();
		
		System.out.println("Bill is created with bill Number : "+randomUUID);
		
		return randomUUID.toString();
		
		
		
	}
	
	
	public String placeOrder() {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Your order is placed");
		
		return "Order is placed with";
		
	}
	
	public void updateInvantory() {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Invantory is updated");
	}
	

}
