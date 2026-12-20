package functional;

import java.util.function.Consumer;

public class Consumer1 {
	public static void main(String[] args) {
		Consumer<String> printMessage = new Consumer<String>() {
			
			@Override
			public void accept(String t) {
				System.out.println("Message:"+t);
				
			}
		};
		printMessage.accept("ram");
	}

}
