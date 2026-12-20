package mapping;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeEntity {
	
	private Integer employeeId;
	private String empName;
	private List<AddressEntity> addresses;

}
