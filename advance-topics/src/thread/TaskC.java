package thread;

public class TaskC {

	public void m1() {
		System.out.println("m1 method is executing");

		for (int i = 0; i <= 100; i++) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}

}
