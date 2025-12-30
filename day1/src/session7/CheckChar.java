package session7;

import java.util.Scanner;

public class CheckChar {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter any character: ");
		char ch=sc.next().charAt(0);
		
		if(ch>=65 && ch<=90 || ch>=97 && ch<=122)
			System.out.println("Its a character !!");
		else if (ch>=48 && ch<=57) 
			System.out.println("Its a number !!");
		
		else
			System.out.println("Its a symbol !!");
		

	}

}
