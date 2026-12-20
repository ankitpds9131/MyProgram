package thread;

public class Test05 {

	
	public static void main(String[] args) {
		
		
		long startTime = System.currentTimeMillis();
		
		TaskA taskA = new TaskA();
		
		Thread th1 = new Thread(()-> taskA.m1());
		th1.start();
		
		TaskB taskB = new TaskB();
		Thread th2 = new Thread(()->taskB.m1());
		th2.start();

		
		long entTime = System.currentTimeMillis();
		
		System.out.println("Total time taken to complete the process : "+(entTime-startTime));
		
		// 20887
		
	}
}
