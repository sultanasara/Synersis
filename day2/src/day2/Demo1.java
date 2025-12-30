package day2;

public class Demo1 {

	////******* local variables cannot be static ************
	
	int z=20;  //global non-static variable
	
	public static void main(String[] args) {
		int a=10;  //local and non-static variable
		Demo1 d=new Demo1();
		d.m1();
//		System.out.println(z);  //cant access coz its non-static variable with obj ref only v can access
	}
	
	public void m1() {  //nono-static method

//		System.out.println(a);  //cant access since its in local scope
//		System.out.println(new Demo1().x);  //after creating objs also v cant access it.
		
		System.out.println(z);  //can access since its non-static variable n method, and obj is created in main()
//		System.out.println(x);
		
		new Demo2().m3();   ////indirectly v r accessing the private member
	}

}


class Demo2{
	private int x=345; ///since its private we cant access outside the class
	public void m3() {
		System.out.println(x);   ///indirectly v can access outside the class by using method
	}
}

class Demo3{
	 static int a;
	 static int b=20;
	 
	 static {
		 System.out.println("greetings");
	 }
	 public static void main(String[] args) {
		System.out.println("Welcome");
	}
}
