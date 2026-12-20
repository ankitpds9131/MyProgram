package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Test02 {
	public static void main(String[] args) {
		
		Address addr1 = new Address(464774,"Deori");
		Address addr2 = new Address(452001,"Bhopal");
		Address addr3 = new Address(442001,"Indore");


		
		Workers w1 = new Workers(1,"Ram", 9981,addr1);
		Workers w2 = new Workers(3,"Shyam", 8819,addr2);

		Workers w3 = new Workers(2,"Sita", 4949,addr3);

		Workers w4 = new Workers(7,"Mohan", 3132,addr2);

		Workers w5 = new Workers(6,"Aarav", 1241,addr1);

		Workers w6 = new Workers(5,"Suraj", 2212,addr2);

		Workers w7 = new Workers(4,"Satyam", 8819,addr1);

		Workers w8 = new Workers(8,"Sohan", 8383,addr3);
		
		List<Workers> asList = Arrays.asList(w1,w2,w3,w4,w5,w6,w7,w8);
		
		MyPredicate predicate = new MyPredicate();
		
		//1010
		
		asList.stream().filter(predicate);
		
		List<Workers> filter = filter(asList, x->x.getAddress().getCity().equals("Bhopal"));
		System.out.println(filter);
		
		
		
		
	}
	
	
	public static List<Workers> filter(List<Workers> workers, Predicate<Workers> predicate){
		List<Workers> workersList = new ArrayList<>();
		//w1
		for(Workers worker : workers) {
			boolean result = predicate.test(worker);
			if(result == true) {
				workersList.add(worker);
			}
		}
		return workersList;
	}

}
