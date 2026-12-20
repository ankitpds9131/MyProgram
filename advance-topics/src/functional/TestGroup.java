package functional;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestGroup {
	public static void main(String[] args) {
		StudentDto dto1 = new StudentDto(1, "Ankit");
		StudentDto dto2 = new StudentDto(2, "Ankit");
		StudentDto dto3 = new StudentDto(3, "Ankit");
		StudentDto dto4 = new StudentDto(4, "Ansh");
		StudentDto dto5 = new StudentDto(5, "Ansh");
		StudentDto dto6 = new StudentDto(6, "Ajay");
		StudentDto dto7 = new StudentDto(7, "Amit");
		StudentDto dto8 = new StudentDto(8, "Ankit");
		StudentDto dto9 = new StudentDto(9, "Ankit");
		
		List<StudentDto> asList = Arrays.asList(dto1,dto2,dto3,dto4,dto5,dto6,dto7,dto8,dto9);
		
		//Map<String, Integer> groupByName = groupByName(asList);
		//System.out.println(groupByName);
		
		String str = "copart india pvt ltd";
		Map<Character, Long> collect2 = str.chars().mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(collect2);
		
		String  strr = "Ankit Ashish";
		strr.chars().mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		
		Map<String, Long> collect = asList.stream().collect(Collectors.groupingBy(StudentDto::getSName,Collectors.counting()));
		System.out.println(collect);
	}
	
	public static Map<String , Integer> groupByName(List<StudentDto> dtos){
		
		Map<String, Integer> sMap = new HashMap<>();
		
		for(StudentDto dto : dtos) {
			Integer num = sMap.get(dto.getSName());
			if(num!=null) {
				num = num+1;
				sMap.put(dto.getSName(), num);		
			}else {
				sMap.put(dto.getSName(), 1);
			}
			
		}
		return sMap;
	}

}
