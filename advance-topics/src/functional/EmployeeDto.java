package functional;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeDto implements Comparable<EmployeeDto>{

	private Integer empId;
	private String empName;
	private Integer dept;
	@Override
	public int compareTo(EmployeeDto dto) {
		return this.empId.compareTo(dto.getEmpId());
	}
}
