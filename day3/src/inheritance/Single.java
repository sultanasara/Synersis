package inheritance;

public class Single {
	int a;
	float f;
	
	public  Single() {
		System.out.println("No arguments constructors !!");
	}

	public Single(int a, float f) {
		
		this.a = a;
		this.f = f;
	}
	
	public void details() {
		System.out.println("From single class  !!!");
	}
	
}

class Inherited extends Single{
	String s="Qwerty";
	int x;
	
	public Inherited() {
		System.out.println("From inherited class and no args constructor...");
	}

	public Inherited(String s, int x) {
//		super();
		this.s = s;
		this.x = x;
	}
	
	
}