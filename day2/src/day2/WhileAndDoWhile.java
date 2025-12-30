package day2;

public class WhileAndDoWhile {

	public static void main(String[] args) {
		int a=5, b=10, c=0;
		while (a>b) {
			c++;
			System.out.println("Value of b: " + b);
		}
		System.out.println("Iterations performed: " +c);
		
		System.out.println("=============");
		
		int x=5, y=10, count=0;
		do {
			count++;
			System.out.println("Value of b: " +b);
		} while (a>b);   
		System.out.println("Iterations performed: " +count);
		
		
	}

}
