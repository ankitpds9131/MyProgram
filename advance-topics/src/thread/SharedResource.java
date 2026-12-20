package thread;

public class SharedResource {

	private boolean available = false;

	public synchronized void produce() throws InterruptedException {

		if(available) {
			wait();
		}
		System.out.println("coocking chapati...");
		available = true;
		notify(); // Notify waiting threads
	}
	
	
	
	public synchronized void consume() throws InterruptedException {
       
		if(!available) {
			wait(); //wait if chapati is not available
		}
		
        System.out.println("Consuming chapati means chapati finish...");
        available = false;
        notify(); // Notify waiting threads
    }
	
	

}
