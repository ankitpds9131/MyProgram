package multithreading;

public class Mtest1 {


	
	public static void main(String[] args) throws InterruptedException {
		Thread th1 = new Thread(()->{
			for(int i = 0;i<=100;i++) {
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println(i);
				
			}
		}); 
		
		
		
		
		
		Thread th2 = new Thread(()->{
			for(int i = 200;i<=300;i++) {
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println(i);
				
			}
		});
		
		th1.start();
		
		th2.start();
	}

}
