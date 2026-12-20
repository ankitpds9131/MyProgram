package exceptionhandling;

import java.util.List;

public class Test01 implements Cloneable{

	public static void main(String[] args) throws ClassNotFoundException, CloneNotSupportedException, ArrayIndexOutOfBoundsException, NoSuchFieldException{

		
		
		
		Class.forName(args[0]);

		System.out.println("hey user you have passed " + args[2] + " as method argument");
		m1();

	}
	
	public static void m1() throws ClassNotFoundException, CloneNotSupportedException, ArrayIndexOutOfBoundsException, NoSuchFieldException{
		
		
			int[] arr = {1,2,3};

			Class.forName("exceptionhandling.Test01");
			
			Test01 obj = new Test01();
			Test01 clone = (Test01)obj.clone();
			
			
			System.out.println(arr[3]);
			
			
			
			
			

		
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	
	
	
}
