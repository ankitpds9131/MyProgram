package inheritance;

public class Truck extends Vechile{

	
	public Truck(long chechisNumber, String truckNumber,String truckName) {
		super(chechisNumber);
		this.truckNumber = truckNumber;
		this.truckName = truckName;
	}
	
	private String truckName;
	private String truckNumber;
}
