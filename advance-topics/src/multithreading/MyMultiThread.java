package multithreading;

public class MyMultiThread {
	
	public static void main(String[] args) {
		
		
		Runnable runnable = ()->{
			System.out.println(Thread.currentThread().getName());
		};
		
		
		
		
		Thread th1 = new Thread(runnable);
		th1.setName("MyCustomThread-1");
		
		Thread th2 = new Thread(runnable);
		th2.setName("MyCustomThread-2");

		
		System.out.println(Thread.currentThread().getName());
		
		th1.start();
		th2.start();
	}
	
	

}
