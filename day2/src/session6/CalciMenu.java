package session6;

import java.util.Scanner;

public class CalciMenu {

	public void menu() {
		Scanner sc= new Scanner(System.in);
		int choice;
		System.out.println("Please select any operation");
		boolean flag=true;
		while(flag) {
		
		System.out.println("1: Addition \n 2: Subtraction \n 3: Multiplication \n 4: Division \n 5: Exit: ");
		choice=sc.nextInt();
		int a,b;
		
		switch (choice) {
		case 1:
			System.out.println("enter first num: ");
			a=sc.nextInt();
			System.out.println("enter second num: ");
			b=sc.nextInt();
			System.out.println("Additon= " + (a+b));
			break;
			
		case 2:
			System.out.println("enter first num: ");
			a=sc.nextInt();
			System.out.println("enter second num: ");
			b=sc.nextInt();
			System.out.println("Subtraction: " +(a-b));
			break;
			
		case 3:
			System.out.println("enter first num: ");
			a=sc.nextInt();
			System.out.println("enter second num: ");
			b=sc.nextInt();
			System.out.println("Multiplication= "+ (a*b));
			break;
			
		case 4:
			System.out.println("Enter first number: ");
			double a1=sc.nextDouble();
			System.out.println("Enter second number: ");
			double b1=sc.nextDouble();
			if (b1!=0) {
				System.out.println("Division= " + (a1/b1));
			}
			else {
				System.out.println("Cannot divide by zero ");
			}
			break;
			
		case 5:
			flag=false;
			System.out.println("Exiting the menu......");
			break;
			
		default:
			System.out.println("Entered invalid option");
			break;
		}
		}
}

}
