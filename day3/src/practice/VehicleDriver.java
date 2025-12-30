package practice;

abstract class Vehicle{
	String speed;  
	abstract void start( String speed);
	abstract void stop();
	
}

//***********************

class Car extends Vehicle{

	@Override
	void start(String speed) {
		// also variable speed can be used like this: speed="60Kmph;
		System.out.println("^^^^^^^^ START ^^^^^^^^^ \n"+"From  Car class and speed given is : "+speed);
	}

	@Override
	void stop() {
		System.out.println("//// STOP \\\\\\");
	}
	
}

//***********************

class Bike extends Vehicle{

	@Override
	void start(String speed) {
		System.out.println("||||| START ||||| \n"+"From Bike class and speed given is: "+speed);
		
	}

	@Override
	void stop() {
		System.out.println("//// ^^^^ STOP ^^^^ \\\\\\");
	}
	
	
}
public class VehicleDriver {

	public static void main(String[] args) {
		Car c=new Car();
		c.start("60Kmph");
		c.stop();
		
		System.out.println();
		System.out.println("=============");
		System.out.println();
		
		Bike b=new Bike();
		b.start("15Kmp");
		b.stop();
	}

}
