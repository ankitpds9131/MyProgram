package practice;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Workers {
	private int id;
	private String name;
	private long mobNUm;
	private Address address;

}
