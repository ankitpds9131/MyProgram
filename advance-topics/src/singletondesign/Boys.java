package singletondesign;

class Boys {

	// What is singleton design pattern
	// Answer allow only once instance creation of any class is called singleton

	private static Boys INSTANCE;

	private Boys() {

	}

	public void m1() {
		System.out.println("Object is created by m1 method");
	}

	public static Boys getObject() {
		if (INSTANCE == null) {
			INSTANCE = new Boys();
		}
		return INSTANCE;

	}

}
