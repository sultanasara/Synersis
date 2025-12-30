package session4;

import java.util.Scanner;

public class DriverBall {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Ball b1=new Ball();
		System.out.println("Enter radius: ");
		b1.radius=sc.nextDouble();
		System.out.println("Enter a color: ");
		b1.color=sc.next();
		Ball b2=new Ball();
		System.out.println("Enter radius: ");
		b2.radius=sc.nextDouble();
		System.out.println("Enter a color: ");
		b2.color=sc.next();
		
		System.out.println(b1.radius +" , "+ b1.color+" from object reference1 ");
		System.out.println(b2.radius +" , "+ b2.color+" from object reference2 ");
	}
}
