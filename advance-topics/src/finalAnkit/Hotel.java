package finalAnkit;

import java.util.Comparator;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hotel implements Comparator<Hotel>{
	private int Id;
	private String name;
	@Override
	public int compare(Hotel o1, Hotel o2) {
		int compareTo = o1.getName().compareTo(o2.getName());
		return compareTo;
	}
	
	

}
