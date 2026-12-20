package thread;

public class Test01 {

	
	public static void main(String[] args) throws InterruptedException {
		
		PaymentService service = new PaymentService();
		
		
		//m1();
		
		// main thread
		
		System.out.println("Other lines of code");
		
		long startTime = System.currentTimeMillis();
		
		
		Thread th1 = new Thread( ()-> service.generateBillNumber(), "My Thread 1");
		
		th1.setPriority(Thread.MAX_PRIORITY);
		th1.start(); //no wait
		
		Thread th2 = new Thread( ()-> service.placeOrder());
		th2.setPriority(Thread.MIN_PRIORITY);
		th2.start(); //no wait
		
		Thread th3 = new Thread( ()-> service.updateInvantory());
		th2.setPriority(Thread.NORM_PRIORITY);

		th3.start(); //no wait
		
		String name = Thread.currentThread().getName();
		System.out.println(name);
		
		System.out.println(th1.getName());
		
		
		System.out.println("I am not waiting for anyone at this point of time");
	
		//main thread is saying I'll wait until th1 finish
		//one thread will wait until the existing thread finish their execution
		
		th1.join();
		th2.join(500);
		th3.join(500);
		
		
		long entTime = System.currentTimeMillis();
		
		
		System.out.println("Total Time Taken : "+ (entTime-startTime));
		
		
	}
	
	public static void m1() {
		
		
		System.out.println("M1 method logic is executing");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("M1 method logic finished");

		
		
		
	}
	
	
}

