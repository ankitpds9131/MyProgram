package serilazaible;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Test03 {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Scanner scan = new Scanner(System.in);
		System.out.println("Hey user you want to read data press 2  or you want to write data press 1" );
		int num = scan.nextInt();
		if(num==1) {
			writeData();
		}else {
			readData();
		}
	}
	
	public static void writeData() throws IOException {
		Scanner scan = new Scanner(System.in);
		Student s = new Student();
		System.out.println("Enter Student id");
		s.setId(scan.nextInt());
		System.out.println("Enter Student name");
		s.setName(scan.next());
		
		
		FileOutputStream fos = new FileOutputStream("s"+s.getId()+".ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(s);
		oos.close();
		scan.close();
		
	}
	
	public static void readData() throws ClassNotFoundException, IOException {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Student Id");
		
		int id = scan.nextInt();
		FileInputStream fis = new FileInputStream("s"+id+".ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Student object = (Student)ois.readObject();
		System.out.println(object);
		ois.close();
		scan.close();
	}

}
