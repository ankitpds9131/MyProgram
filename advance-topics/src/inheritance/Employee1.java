package inheritance;

import lombok.ToString;

@ToString
public final class Employee1 {

	private final Integer empId;
	private final String empName;
	
	
	public Employee1(Integer empId,String empName) {
		this.empId = empId;
		this.empName = empName;
	}
	
	public Integer getEmpId() {
		return empId;
	}
	
	public String getEmpName() {
		return empName;
	}
	
	//this 2020
	//obj 1010
	public Employee1(Employee1 obj) {
		
		
		//2020.empId = 1010.empId
		this.empId = obj.empId;
		
		//2020.empName = 1010.empName
		this.empName = obj.empName;
	}

	
}
