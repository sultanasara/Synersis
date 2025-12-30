package inheritance;

public class ShoesConstEx {

	String color;
	double price;
	boolean availiablility;
	
	public ShoesConstEx() {
		System.out.println("^^^^^^^^^Welcome to shoe Hub ^^^^^^^");
	}
	
	public ShoesConstEx(double p, String c, boolean a) {
		System.out.println(price);  //-->0.0(since used var name as price not p so OP is 0.0
		price=p;    // if varName is same as formal arg then it will assign 1200.0
		System.out.println(p+" "+c+" "+a);
	}
	
	public static void main(String[] args) {
		ShoesConstEx s=new ShoesConstEx();
		new ShoesConstEx(1200.0, "Red", false);  //-->
		

	}

}
