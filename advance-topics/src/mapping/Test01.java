package mapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import finalAnkit.Employee;

public class Test01 {

	public static void main(String[] args) {

		List<AddressDto> addresses1 = new ArrayList<>();
		List<AddressDto> addresses2 = new ArrayList<>();

		List<MobileDto> mobileList1 = new ArrayList<>();
		List<MobileDto> mobileList2 = new ArrayList<>();

		List<MobileDto> mobileList3 = new ArrayList<>();
		List<MobileDto> mobileList4 = new ArrayList<>();

		MobileDto mobileDto1 = new MobileDto("Airtel", "P", 8819040787l);
		MobileDto mobileDto2 = new MobileDto("BSNL", "T", 9131512302l);

		MobileDto mobileDto3 = new MobileDto("Airtel", "P", 9993710022l);
		MobileDto mobileDto4 = new MobileDto("BSNL", "T", 9813791055l);

		MobileDto mobileDto5 = new MobileDto("Airtel", "P", 8819040787l);
		MobileDto mobileDto6 = new MobileDto("BSNL", "T", 9131512302l);

		MobileDto mobileDto7 = new MobileDto("Airtel", "P", 9993710022l);
		MobileDto mobileDto8 = new MobileDto("BSNL", "T", 9813791055l);

		mobileList1.add(mobileDto1);
		mobileList1.add(mobileDto2);
		mobileList2.add(mobileDto3);
		mobileList2.add(mobileDto4);
		mobileList3.add(mobileDto5);
		mobileList3.add(mobileDto6);
		mobileList4.add(mobileDto7);
		mobileList4.add(mobileDto8);

		AddressDto addressDto1 = new AddressDto("Deori", 464774, mobileList1);
		AddressDto addressDto2 = new AddressDto("Raisen", 482001, mobileList2);

		AddressDto addressDto3 = new AddressDto("Udaipura", 462001, mobileList3);
		AddressDto addressDto4 = new AddressDto("Bhopal", 482001, mobileList4);

		addresses1.add(addressDto1);
		addresses1.add(addressDto2);
		addresses2.add(addressDto3);
		addresses2.add(addressDto4);

		EmployeeDto empDto1 = new EmployeeDto(1, "RAHUL", addresses1);
		EmployeeDto empDto2 = new EmployeeDto(1, "SUBHASH", addresses2);

		List<EmployeeDto> empList = Arrays.asList(empDto1, empDto2);
		
		//List<String> collect = empList.stream().map(convertToName).collect(Collectors.toList());
		//System.out.println(collect);
		
		Stream<EmployeeDto> stream = empList.stream();
		Stream<AddressDto> flatMap = stream.flatMap(emp->emp.getAddresses().stream());
		
		//flatMap.map(convertToCity).collect(Collectors.toList())
		
		
		

		System.out.println(empList);

	}
	
	
	public static Function<MobileDto, MobileEntity>convetToMobEntity = dto->MobileEntity.builder()
			.mobileNumber(dto.getMobileNumber())
			.serviceProvider(dto.getServiceProvider())
			.type(dto.getType())
			
			
			
			.build();
	
	
	
	public static Function<AddressDto, AddressEntity> convertToAddressEntity= dto->AddressEntity.builder()
			.city(dto.getCity())
			.pinCode(dto.getPinCode())
			.mobiles(dto.getMobiles().stream().map(convetToMobEntity).collect(Collectors.toList()))
			
			
		
			
			.build();
	
	
	
	public static Function<EmployeeDto, EmployeeEntity> convertToEmpEntity = empDto->EmployeeEntity.builder()
			.employeeId(empDto.getEmployeeId())
			.empName(empDto.getEmpName())
			.addresses(empDto.getAddresses().stream().map(convertToAddressEntity).collect(Collectors.toList()))
			
			
			
			
			
			.build();
	
	public static List<EmployeeEntity> convertToEntity(List<EmployeeDto> dtos) {
		return dtos.stream().map(convertToEmpEntity).collect(Collectors.toList());

	}

}
