package interfaces;

class Test{
	public final void m1() {
		System.out.println("from test class..");
	}
}

public class FinalKeyword  extends Test{
	
//	@Override
//	public void m1() {
//		// we cant override final method
//	}
	
	final int i=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		i=20; //
	}
}
