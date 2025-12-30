package practice;

abstract class Device{

	public Device() {
		System.out.println("from Device...");
	}
	abstract void brand();
	
}

 //************

abstract class Mobile extends Device{
	public Mobile() {
		System.out.println("From Mobile class which is abstract....");
	}
	
}

public class SmartPhone extends Device{

	@Override
	void brand() {
		System.out.println("Brand is: Iphone");
		
	}
	
	public static void main(String[] args) {
		SmartPhone s=new SmartPhone();
		
		
	}

}
