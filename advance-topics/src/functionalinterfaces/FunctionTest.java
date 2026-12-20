package functionalinterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import functional.EmployeeDto;
import functional.EmployeeEntity;
import functional.EmployeeMapper;

public class FunctionTest {

	public static void main(String[] args) {
		FunctionImpl impl = new FunctionImpl();
		// m1((t)->t+t);

		// m3("Ankit");
		// m2((t)->t.toUpperCase(),"ashish");
		// sum(10,20);
		m4((m) -> m % 2 == 0, 11);
		m5((r) -> {
		});
		m5(() -> 10);
		m5((dto) -> {
			EmployeeEntity entity = new EmployeeEntity();
			// BeanUtils.copyProperties(dto,entity);
			return entity;
		});
		m7((entity) -> {
			EmployeeDto dto = new EmployeeDto();
			return dto;
		});
		
		
	
		
		List<EmployeeDto> empDtos = new ArrayList<>();
		
				
		
		
		
		
		

	}

	public static void m1(Function<Integer, Integer> fun) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter aa number for squre");
		int num = scan.nextInt();
		System.out.println(fun.apply(num));

	}

	public static void m2(Function<String, String> fun, String name) {
		System.out.println(fun.apply(name));
	}

	public static void m3(String name) {
		System.out.println(name);
	}

	public static void sum(int a, int b) {
		System.out.println("sum is " + (a + b));
	}

	public static void m4(Predicate<Integer> p, Integer num) {
		boolean result = p.test(num);
		System.out.println(result);
	}

	public static void m5(Consumer<Integer> c) {
		c.accept(10);
	}

	public static void m5(Supplier<Integer> s) {
		Integer integer = s.get();
		System.out.println(integer);
	}

	public static void m5(Function<EmployeeDto, EmployeeEntity> fun) {

	}

	public static void m7(Function<EmployeeEntity, EmployeeDto> fun) {

	}

	public static List<EmployeeEntity> convertToEntities(List<EmployeeDto> dtos) {
		return dtos.stream().map(dto -> EmployeeEntity.builder().build()).collect(Collectors.toList());
	}

}
