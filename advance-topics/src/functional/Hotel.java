package functional;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hotel implements Comparable<Hotel>{
	
	private Integer mgrId;
	private String mgrName;
	private String Address;
	@Override
	public int compareTo(Hotel dto) {
		return  this.getMgrId().compareTo(dto.getMgrId());
		
	}

}
