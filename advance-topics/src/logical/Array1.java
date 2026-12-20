package logical;

import java.util.HashSet;
import java.util.Set;




public class Array1 {
	
	

static {
	System.out.println("Hey This block is executed while class is loaded into JVM");
}
	
	
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,3,4,5};
		HashSet<Integer> seen = new HashSet<>();
		HashSet<Integer> duplicate = new HashSet<>();
		
		for (int num : arr) {
			if(!seen.add(num)) {
				duplicate.add(num);
				
			}
		}
		System.out.println("duplicate is "+ duplicate);
			
		
	}

}
