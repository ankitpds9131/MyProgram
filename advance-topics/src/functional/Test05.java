package functional;

public class Test05 {
	public static void main(String[] args) throws CloneNotSupportedException {
	 Vehicle v1 = new Vehicle("MP09zd2970", "Car");
	 Rto r1 = new Rto("Mp", "Bhopal", v1);
	 Rto r2 =(Rto)r1.clone();
	 System.out.println(r1);
	// System.out.println(r2);
	 r1.getVehicle().setVehicleType("VenetyVen");
	 System.out.println(r2);
	 
	}

}
