package exception;

public class DriverTypeCasting {

	public static void main(String[] args) {
		Child c= new Child();
		System.out.println(c.c+" "+c.p);
		
		Parent p= new Child();
		System.out.println("-----"+p.p);
		p.show();
		System.out.println("==========");
//		System.out.println(p.c); unable to access child memeber
//		to access child class members v need to do downcasting
		System.out.println("After downcasting...");
		Child c1=(Child) p;
		System.out.println(c1.c+"--"+c1.p);
		
	}

}
