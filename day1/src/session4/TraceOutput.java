package session4;

public class TraceOutput {

	public static void main(String[] args) {
		
		int a=20;
		int b=40;
		boolean res=a++ > b && b++ < a;  //20>40 && 40<21; 
		// since a is being used again so in sopln v will get a=21; but b=40 only
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(res);
		
	}

}
