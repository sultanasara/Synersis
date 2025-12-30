package inheritance;

class A{
	A(){
		this(12);
		System.out.println("default/no args constructor...");
	}
	
	A(int a){
		this(20, 25.5f);
		System.out.println("1 args constructor...");
	}
	
	A(int a, float f){
		this(35.8f,30);
		System.out.println("2 args constructor...");
	}
	
	A(float f, int a){
		System.out.println("swapped and 2 args constructor...");
	}
}

/// using this() v can achieve constructor chaining
public class ConstructorChaining {

	public static void main(String[] args) {
//		new A(); //in binding only default or no arg const will be executed
//		new A(12);
		
		//// so for calling each const we need 1 separate obj creation to avoid that v can using this() in each const
		new A();
		
	}

}
