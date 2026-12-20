package functional;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import constructor.Main;

public class Test03 {
	public static void main(String[] args) {
		Hotel h1 = new Hotel(5, "Ram", "Bhopal");
		Hotel h2 = new Hotel(4, "Ansh", "Bhopal");
		Hotel h3 = new Hotel(3, "Adi", "Deori");
		Hotel h4 = new Hotel(2, "anand", "Deori");
		Hotel h5 = new Hotel(1, "Shyam", "Udaipura");
		
		
		List<Hotel> asList = Arrays.asList(h1,h2,h3,h4,h5);
		
		Iterator<Hotel> iterator = asList.iterator();
		while(iterator.hasNext()) {
			Hotel hotel = iterator.next();
		}
		
		
	}

}
