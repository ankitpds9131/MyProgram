package thread;

public class TaskA {

	public void m1() {
		
		System.out.println("M1 method is executing in Task A class");
		
		for(int i=0;i<100;i++){
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println(i);
		}
		System.out.println("M1 method is Finished in Task A class");

		
		
	}
	
	
}
