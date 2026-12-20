package functional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListAcending {
	public static void main(String[] args) {
	List<Integer> asList = Arrays.asList(3,2,1,4,5,6,8,7);
	asList.stream().sorted().forEach(System.out::println);
	List<Integer> collect = asList.stream().sorted((a,b)->{
		if(a>b) {
			return 1;
		} else if(a<b) {
			return -1;
			
		} else {
			return 0;
		}
	}).collect(Collectors.toList());
	System.out.println(collect);
	
	}
	
	
	
	
	

}
