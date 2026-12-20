package thread;

public class Test06 {
	public static void main(String[] args) {
		 TaskC c = new TaskC();
		 Thread th1 = new Thread(()->c.m1());
		 th1.start();
		 
		 TaskD d = new TaskD();
		 Thread th2 = new Thread(()->d.m1());
		 th2.start();
		 
				
	}

}
