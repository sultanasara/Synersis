package session4;

import java.util.Scanner;

public record NaturalNumber() {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any interger value: ");
		int m=sc.nextInt();
		
		for (  ; m>0; m--) {
			System.out.println(m);
		}
	}
}
