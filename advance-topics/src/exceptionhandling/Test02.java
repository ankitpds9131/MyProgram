package exceptionhandling;

public class Test02 {

	
	public static void main(String[] args) throws ClassNotFoundException {
		
		new Test02().m1();
		
	}
	
	public void m1() throws ClassNotFoundException {
		
		Class.forName("abc");
		
		System.out.println("Hello after class load");
		
		try {
			Class.forName("abc");
		} catch(ClassNotFoundException | NoClassDefFoundError cnf) {
			cnf.printStackTrace();
		} catch (Exception e) {
			throw e;
		} catch (Throwable th) {
			
		}
		System.out.println("Hello after exception");
		
		
		
		
		
		
		
	}
	
}
