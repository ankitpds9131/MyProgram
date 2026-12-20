package functional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestSort {

	
	public static void main(String[] args) {
		List<EmployeeDto> listEmp = Arrays.asList(new EmployeeDto(1, "Ram",10),new EmployeeDto(3,"Ram",10),new EmployeeDto(2,"Ayush",20),new EmployeeDto(4,"Shyam",30));
		List<EmployeeDto> sortedListByName = listEmp.stream().sorted((a,b)->a.getEmpName().compareTo(b.getEmpName())).collect(Collectors.toList());
		List<EmployeeDto> sortedById = listEmp.stream().sorted((a,b)->a.getEmpId().compareTo(b.getEmpId())).collect(Collectors.toList());
		List<String> listOfEmpNames = listEmp.stream().map((e1)->e1.getEmpName()).collect(Collectors.toList());
		
		
		
		listEmp.stream().collect(Collectors.groupingBy((dto)->dto.getEmpName(), Collectors.counting()));
		
		
		
		//Map<Integer, List<EmployeeDto>> empMap = listEmp.stream().collect(Collectors.groupingBy(EmployeeDto::getDept));
		//Map<Integer, List<EmployeeDto>> empGroup = groupingBy(listEmp);
		
		Map<Integer, Integer> groupingByAndCounting = groupingByAndCounting(listEmp);
		System.out.println(groupingByAndCounting);
		
		//System.out.println(empGroup);
		
		
		Map<Integer,Integer> myMap = new HashMap<>();
		
		myMap.put(10, 3);
		myMap.put(20, 1);
		myMap.put(40, 1);
		myMap.put(60, 1);
		
		
		Integer myVal = myMap.get(20);
		System.out.println(myVal);
		
		
		List<EmployeeDto> collect = listEmp.stream().sorted((e1,e2)->e1.getEmpId().compareTo(e2.getEmpId())).collect(Collectors.toList());
		
		List<EmployeeDto> collect2 = listEmp.stream().sorted().collect(Collectors.toList());
		
		System.out.println("Sorted undefined "+collect2);
		
		System.out.println(" Sorted employee : "+collect);
		
		
	}
	
	public static Map<Integer,List<EmployeeDto>> groupingByName(List<EmployeeDto> dtos){
		
		Map<Integer,List<EmployeeDto>> empMap = new HashMap<>();
		
		for(EmployeeDto dto : dtos) {
			List<EmployeeDto> empDto = empMap.get(dto.getDept());
			if(empDto != null) {
				empDto.add(dto);
			} else {
				List<EmployeeDto> asList = new ArrayList<>();
				asList.add(dto);
				empMap.put(dto.getDept(), asList);
			}
		}
		
		
		return empMap;
	}
	
	public static Map<Integer,Integer> groupingByAndCounting(List<EmployeeDto> dtos){
		
		Map<Integer,Integer> empMap = new HashMap<>();
		
		for(EmployeeDto dto : dtos) {
			
			Integer exist  = empMap.get(dto.getDept());
			if(exist != null) {
				exist = exist+1;
				empMap.put(dto.getDept(), exist);
			} else {
				empMap.put(dto.getDept(), 1);
			}
			
		}
		return empMap;
		
	}
	
	
}
