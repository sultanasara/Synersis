package activity;

import java.util.Scanner;

public class BagDriver {

	public static void main(String[] args) {
		Bag bag=new Bag();
		
		Scanner sc=new Scanner(System.in);
		boolean flag=true;
		
		while(flag) {
		System.out.println("*******  Menu: ********\n");
		System.out.println("1: Add ball");
		System.out.println("2: Remove Ball \n3: check  bag is empty or not\n4: show game that can be played \n5:Exit");
		int choice=sc.nextInt();
		
		
			switch (choice) {
			case 1:
				System.out.println("a: Basket Ball \nb: Tennis Ball");
				char ch=sc.next().charAt(0);
				
				System.out.println("Enter radius: ");
				double r=sc.nextDouble();
				
				if (ch=='a') {
					
					BB bb=new BB();
					bb.setRadius(r);
					bag.addBall(bb);
									
				} else if(ch=='b') {
					
					Tennis t=new Tennis();
					t.setRadius(r);
					bag.addBall(t);
		
				}
				break;
			case 2:
				bag.removeBall(null);
				break;
				
			case 3:
				if(bag.isBagEmpty()==true)
					System.out.println("The bag is empty..");
				else
					System.out.println("Bag is not empty...");
				break;
			
			case 5:
				flag=false;
				break;
			default:
				System.out.println("Invalid choice");
				break;
			}
		}
		
	}
}
