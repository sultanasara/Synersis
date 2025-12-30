package session7;

import java.util.Scanner;

public class LargestAmongThree {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter 3 numbers to find largest among them: ");
		int a, b,c;
		
		System.out.println("Enter first num: ");
		a=sc.nextInt();
		System.out.println("Enter second num: ");
		b=sc.nextInt();
		System.out.println("Enter third num: ");
		c=sc.nextInt();
		
		
		////Nested If
//		if (a>b) {
//			if (a>c) {
//				System.out.println(a + " is the largest number ");
//			}
//			else {
//				System.out.println( c +" is the largest number");
//			}
//		}else {
//			if(b>c)
//				System.out.println(b+ " is the largest number ");
//			else
//				System.out.println(c+ " is the largest number ");
//		}
		
		
		////else if ladder
		if (a>b && a>c) {
			System.out.println(a + " is the largest num");
		}
		else if (b>c && b>a) {
			System.out.println(b+" is the largest num");
		}
		else {
			System.out.println(c+ " is the largest num");
		}
		
	}

}
