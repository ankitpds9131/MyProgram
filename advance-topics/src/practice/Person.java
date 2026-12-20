package practice;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Person {
	private String firstName;
	private String lastName;
	private String gender;
	private String state;
	private Integer pinCode;

}
