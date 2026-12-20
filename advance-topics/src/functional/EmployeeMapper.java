package functional;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EmployeeMapper {

	public static Function<List<EmployeeDto>, List<EmployeeEntity>> convertToEntityList = dtos -> dtos.stream()
			.map(dto -> EmployeeEntity.builder()
					.empId(dto.getEmpId())
					.empName(dto.getEmpName())
					.build()).collect(Collectors.toList());

}
