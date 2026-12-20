package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;

public class Test03 {
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(1,2,3,4,5);
		MyFun m = new MyFun();
		//List<Integer> collect = asList.stream().map(m).collect(Collectors.toList());
		List<Integer> collect = map(asList, x->x*x*x*x);
		System.out.println(collect);
		MyBinaryoperator myBinaryoperator = new MyBinaryoperator();
		List<Integer> asList2 = Arrays.asList(10,30,40,20,50,60);
		Integer integer = asList2.stream().reduce(myBinaryoperator).get();
		//System.out.println(integer);
		
		
		Integer reduce = reduce(asList2, (a,b)->a+b);
		System.out.println(reduce);
		
		//10 30
		//-20
		//-20 - 40
		//-60 -20 -80
		//-80 -50 130
		//-190
		
	}
	
	
	public static List<Integer> map(List<Integer> listInt, Function<Integer, Integer> fun){
		List<Integer> list = new ArrayList<>();
		for(int x: listInt){
			Integer result = fun.apply(x);
			list.add(result);
		}
		return list;
		
	}
	
	public static Integer reduce(List<Integer> list, BinaryOperator<Integer> o) {
		
		int result = 0;
		for(int num:list) {
			result = o.apply(result, num);
		}
		return result;
		
	}
	


}
