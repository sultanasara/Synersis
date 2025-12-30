package session6;

import java.util.Scanner;

public class Addition {

	public static int addTwoNumbers(int x, int y) {
		return x+y;
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter 2 numbers for addition: ");
		int x, y;
		x=sc.nextInt();
		y=sc.nextInt();
		System.out.println("Addition of 2 numbers is : "+ addTwoNumbers(x, y));
		
	}

}
