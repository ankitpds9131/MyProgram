package constructor;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import finalAnkit.Hotel;

public class TestHotel {
	public static void main(String[] args) {
		Hotel h = new Hotel();
		Hotel h1 = new Hotel(1, "Ram");
		Hotel h2 = new Hotel(1, "Anand");
		Hotel h3 = new Hotel(1, "Shyam");
		Hotel h4 = new Hotel(1, "Geeta");
		Hotel h5 = new Hotel(1, "Laxman");
		Hotel h6 = new Hotel(1, "Abc");
		
		List<Hotel> asList = Arrays.asList(h1,h2,h3,h4,h5,h6);
		List<Hotel> collect = asList.stream().sorted(new Hotel()).collect(Collectors.toList());
		System.out.println(collect);
		
		
	}

}
