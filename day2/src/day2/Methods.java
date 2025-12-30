package day2;

public class Methods {

	public  char m1(char a) {
		System.out.println("non-static and 1 args. method..");
		return a;
	}
	
	public static void m2() {
		System.out.println("from static method..");
	}
	
	public static void main(String[] args) {
		Methods m=new Methods();
		System.out.println("from main method ..");
		m.m1('x');
		m2();
		

	}

}
