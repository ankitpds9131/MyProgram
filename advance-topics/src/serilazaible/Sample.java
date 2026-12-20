package serilazaible;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Sample {
	public static void main(String[] args) {
		try {
			Employee e1 = new Employee();
			FileOutputStream fos = new FileOutputStream("emp.txt");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
