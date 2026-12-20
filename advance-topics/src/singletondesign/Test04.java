package singletondesign;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Test04 {

	
	public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
	
		
		Constructor<ProcessorUnit> constructor = ProcessorUnit.class.getDeclaredConstructor();
		constructor.setAccessible(true);
		ProcessorUnit newInstance = constructor.newInstance(args);
		
		System.out.println(System.identityHashCode(newInstance));
		
		
		//creating object using reflection API
	
		
		
		
		
	
		

		
		
		
			
		
		
	}
}
