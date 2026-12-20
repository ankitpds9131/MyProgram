package factory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class Test01{

	public static void main(String[] args) {
		
		List<Integer> myList = new ArrayList<>();
		myList.add(10);
		myList.add(20);
		myList.add(30);
		
		List<Integer> newList = map((num)->num*num*num, myList);
		System.out.println(newList);
		
		
		
		
		
	}
	
	
	public static List<Integer> map(Function<Integer, Integer> myFun, List<Integer> list) {

		List<Integer> newList = new ArrayList<>();
		for (Integer num : list) {
			newList.add(myFun.apply(num));
		}
		return newList;

	}
	
	
	
	
	
	
	
}
