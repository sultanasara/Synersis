package session4;

public class IncrementPreAndPost {
	public static void main(String[] args) {
		int a=10;
		int b=20;
		
		System.out.println(a++);
		System.out.println(b--);
		System.out.println(++a);
		System.out.println(--b);
		System.out.println(++a +60+ + ++a);
		System.out.println(--a + --b + a++ + b++ + "java");
		System.out.println('Z' - a++ + --b/10); //v can also char concat
		
	}
}
