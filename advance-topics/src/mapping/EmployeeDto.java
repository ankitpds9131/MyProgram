package mapping;

import java.io.Serializable;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeDto implements Serializable{

	
	private static final long serialVersionUID = 8550519372038370193L;
	private Integer employeeId;
	private String empName;
	private List<AddressDto> addresses;
	
}
