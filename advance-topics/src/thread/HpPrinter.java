package thread;

public class HpPrinter {

	
	private int reminingPage = 0;
	
	public synchronized void printing() {
		

		if(reminingPage == 0) {
			try {
				System.out.println("Please change your cortage and inform us "+reminingPage);
				wait();
				System.out.println("Now cortage is refilled ");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		while(reminingPage>0) {
			System.out.println("Printing document Remining page page is "+ reminingPage);
			reminingPage--;
		}
		
		System.out.println("remining page is 0 please refil cortage");
		
		
		
		
		notify();
		
		
	}
	
	
	public synchronized void refilCortage() {
		
		if(reminingPage !=0) {
			try {
				wait();
				System.out.println("Cortage refil request received");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		reminingPage = 20;
		notify();
		
		
		
	}
	
}
