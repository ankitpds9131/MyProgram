package singletondesign;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Sample {
	public static void main(String[] args) throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
		
		ManagerDto m1 = ManagerDto.m2();
		ManagerDto m2 = ManagerDto.m2();
		System.out.println(System.identityHashCode(m1));
		System.out.println(System.identityHashCode(m2));
		
		Constructor<ManagerDto> declaredConstructor = ManagerDto.class.getDeclaredConstructor();
		declaredConstructor.setAccessible(true);
		ManagerDto m3 = declaredConstructor.newInstance(args);
		System.out.println(System.identityHashCode(m3));
	}

}
