package finalAnkit;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import functional.EmployeeDto;

public class MapA {
	
	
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
