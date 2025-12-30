package session7;

import java.util.Scanner;

public class SimpleIf {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter a number to check if its divisible by 5 : ");
		int num= sc.nextInt();
		
		if(num%5==0)
			System.out.println("Lucky !!! its divisible by 5 ...");
	}

}
