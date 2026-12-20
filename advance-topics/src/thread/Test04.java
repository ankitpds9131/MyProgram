package thread;

public class Test04 {
	public static void main(String[] args) throws InterruptedException {
		A a = new A();
		Thread th1 = new Thread(()->a.m1());
		Thread th2 = new Thread(()->a.m2());
		Thread th3 = new Thread(()->a.m3());
		th1.sleep(1000);
		
		th1.start();
		th2.start();
		th3.start();
	}

}
