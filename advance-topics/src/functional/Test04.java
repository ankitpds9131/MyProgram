package functional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test04 {

	
	public static void main(String[] args) {
		
		EmployeeDto dto1 = new EmployeeDto(1, "Rohan", 10);
		EmployeeDto dto2 = new EmployeeDto(2, "Yadav", 20);
		EmployeeDto dto3 = new EmployeeDto(3, "Rohan", 40);
		
		List<EmployeeDto> dtos = Arrays.asList(dto1,dto2,dto3);
		List<EmployeeEntity> collect = dtos.stream().map((e)->{
			EmployeeEntity entity = new EmployeeEntity();
			entity.setEmpId(e.getEmpId());
			entity.setEmpName(e.getEmpName());
			return entity;
			
		
		}).collect(Collectors.toList());
		System.out.println(collect);
		
		
		List<String> listStr = Arrays.asList("ram","shyam","sohan");
		
		listStr.stream().filter((l)->l.startsWith("s")).map((f)->f.toUpperCase()).forEach(System.out::println);
		
		
		
		


		
	}
}
