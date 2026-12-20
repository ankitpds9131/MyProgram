package inheritance;


//why java dosen't support multiple inheritance

//1. Because of the diamond problem
//2. Because of the super class constructor


// but java support multiple inheritance using Interface

public class C implements X,Y{

	
	
	public static void main(String[] args) {
		
		X x = new C();
		Y y = (C)x;
		
		
		x.m1();
		y.m1();
		
		
	
	}

	@Override
	public void m1() {
		System.out.println("From C");
		
	}

	
	
}
