package overriding;

public class Driver {
	
	public static void main(String[] args) {
		Laptop.m2(); // can access directly static method with classNmae
		
//		new Laptop.m1();// cant create obj for non static methods and cant access
		
//		Laptop.macAddress();/// cant access the abstract method
		
		//// so to access the abstract method we need to give implemetation/body to its child class
		/// 
		
		System.out.println("--------------");
		System.out.println("After creating child class and giving implementation");
		
		LaptopChild child=new LaptopChild();
		child.macAddress();  //now we can access abstract method with its child class reference
		child.m1();
		child.m2();
	}
}
