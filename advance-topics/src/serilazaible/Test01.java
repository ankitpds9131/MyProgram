package serilazaible;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Test01 {

	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Scanner scan = new Scanner(System.in);
		System.out.println("Hey user what do you want to do ? Save data or read data");
		
		
		System.out.println("Enter 1 for write and enter 2 for read");
		
		int num = scan.nextInt();
		if(num == 1) {
			writeData();
		}else {
			readDate();
		}
		
		
		
	}
	
	public static void readDate() throws IOException, ClassNotFoundException {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter employee Id");
		
		int id = scan.nextInt();
		FileInputStream fis = new FileInputStream("emp"+id+".ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employee object = (Employee)ois.readObject();
		System.out.println(object);
		ois.close();
		scan.close();
	}
	
	public static void writeData() throws IOException {
		Scanner scan = new Scanner(System.in);
		Employee emp = new Employee();
		System.out.println("Enter emp Id");
		emp.setId(scan.nextInt());
		
		System.out.println("enter empName");
		emp.setName(scan.next());

		FileOutputStream fos = new FileOutputStream("emp"+emp.getId()+".ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp);
		oos.close();
		scan.close();
		
		
		System.out.println(emp);
	}
	
	
	
	
}
