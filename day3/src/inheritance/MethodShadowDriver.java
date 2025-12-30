package inheritance;

class AB{
	static int a=12;
	
	public static void m1() {
		System.out.println("from AB class");
	}
}

class BB extends AB{
	static int a=24;
	
	public static void m1() {
		System.out.println("from BB class");
	}
}

class CC extends BB{
	static int a=36;
	
	public static void m1() {
		System.out.println("from CC class");
	}
}

public class MethodShadowDriver {

	public static void main(String[] args) {
		//Method shadowing: when we have a variable with same name, same data_type but values are different 
//		and are present in different classes then it is called as method shadowing... 
//		so for which class we make obj priority will be given to that class only and that value will be the ot.
		// its same for static or non-static for both shadowing works same 
		
		CC c=new CC();
		System.out.println(c.a);
		c.m1();
		
		
	}

}
