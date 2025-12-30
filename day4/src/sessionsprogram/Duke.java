package sessionsprogram;

abstract class Bike{
	
	abstract void run();
	
}

public class Duke extends Bike{
	
	public static void main(String[] args) {
		Bike b=new Duke();
		Duke d=new Duke();
		b.run();
		d.driver();
	}
	
	@Override
	void run() {
		System.out.println("Running Safely....");
	}
	
	public void driver() {
		System.out.println("From driver method...");
	}
}
