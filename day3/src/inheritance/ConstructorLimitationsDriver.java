package inheritance;

class Limitation{
	int i=25;
	float f=12.01f;
	
	protected Limitation() {
		System.out.println("Called !!!");
	}
	
	public static void main(String[] args) {
		new Limitation(); ////OT is called !!!
	}
}

//*****************

class Limit2{
	public void Limit2() {
		System.out.println("This is non-static method , not a constructor....$$$$$");
	}
	
	public static void main(String[] args) {
		new Limit2().Limit2();
	}
}

public class ConstructorLimitationsDriver {

	public static void main(String[] args) {
		new Limitation();
		System.out.println("QWRTY?????");   //ConstructorLimitationsDriver is in same package So access is allowed
	}

}
