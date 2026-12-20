package mayy;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Keyy {
	public static void main(String[] args) {
		Map<String,Integer> map = new HashMap<>();
		map.put("One", 1);
		map.put("Two", 2);
		map.put("Three", 3);
		
		Set<String> keys = map.keySet();
		Collection<Integer> values = map.values();
		
		System.out.println(keys);
		System.out.println(values);
		
		
		
		map.entrySet().forEach(entry->{
			
			System.out.println(entry.getKey());
			System.out.println(entry.getValue());
			
		});
		
		map.keySet().forEach(x->{
			System.out.println(x);
		});
		
		
		
		
	
	}

}
