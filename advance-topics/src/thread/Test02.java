package thread;

public class Test02 {

	public static void main(String[] args) {
		
		
		SharedResource resource = new SharedResource();
		
		// Producer thread
        Thread producer = new Thread(()->{
        	try {
        		
        		for(int i=0;i<5;i++) {
        			resource.produce();
        		}
        		
        		
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        });
        
        
        Thread consumer = new Thread(()->{
        	try {
        		
        		for(int i=0;i<5;i++) {
        			resource.consume();
        		}
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        });
        
        
        producer.start();
        consumer.start();
		
		
		
	}
	
	
}
