package constructor;

import clone.Workers;

public class Test02 {
	public static void main(String[] args) throws CloneNotSupportedException {
		//1010
		Field field  = new Field("Bhopal","Deori");
		//2020
		Workers workers1 = new Workers(1, "Ram", field);
		Object clone = workers1.clone();
		Workers workers2 = (Workers)clone;
		workers2.getField().setCity("Mumbai");
		workers2.getField().setTown("bhivandi");
		System.out.println(workers1);
		System.out.println(workers2);
		
		
		
		
		
	}

}
