package finalAnkit;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Mapt {
	public static void main(String[] args) {
		AgentDto dto1 = new AgentDto("Raj", 1);
		AgentDto dto2 = new AgentDto("Raj", 2);
		AgentDto dto3 = new AgentDto("Aman", 3);
		AgentDto dto4 = new AgentDto("Ajay", 4);
		AgentDto dto5 = new AgentDto("Ankit", 5);
		AgentDto dto6 = new AgentDto("Shivay", 6);
		AgentDto dto7 = new AgentDto("Shivay", 7);
		AgentDto dto8 = new AgentDto("RomanRings", 8);
		AgentDto dto9 = new AgentDto("RomanRings", 8);
		List<AgentDto> asList = Arrays.asList(dto1, dto2, dto3, dto4, dto5, dto6, dto7, dto8, dto9);
		
		Map<String, Integer> groupByName = groupByName(asList);
		System.out.println(groupByName);
		String str = "Hello world";
		IntStream chars = str.chars();
		
		Map<Character, Long> collect = chars.mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect);
		List<Integer> asList2 = Arrays.asList(3,11,3,4,5,23,21,121,31,2222);
		 List<Integer> collect2 = asList2.stream().sorted((a,b)->a.compareTo(b)).collect(Collectors.toList());
		System.out.println(collect2);
		System.out.println("small number is "+collect2.get(0));
		System.out.println("greater number is "+collect2.get(collect2.size()-1));
	}

	public static Map<String,Integer>groupByName(List<AgentDto> dtos){
		Map<String,Integer> sMap= new HashMap<>();
		
		for(AgentDto dto :dtos) {
			Integer num = sMap.get(dto.getName());
			if(num!=null) {
				num=num+1;
				sMap.put(dto.getName(), num);
			
				
			}else {
				sMap.put(dto.getName(), 1);
			}
		}
		return sMap;
	}

}
