package overriding;

abstract class Laptop {
	
	abstract void macAddress();  //abstract method and v can have return type for abstract method
	
	public void m1() {
		System.out.println("From non static method.");
	}
	
	public static void m2() {
		System.out.println("From static method.");
	}
}
