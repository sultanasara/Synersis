package session6;

import java.util.Iterator;
import java.util.Scanner;

public class MethodToDisplayHighestPercentage {

	public static String highestPercentage(String s, double d, String s2, double d2) {
		if (d>d2) {
			return "The student with highest percentage is : "+s;
		} else if(d2>d){
			return "The student with highest percentage is : "+s2;
		}
		else {
			return "Both if same percentage";
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String std1, std2;
		double percent1, percent2;

		System.out.println("Enter the Name of student 1: ");
		std1=sc.nextLine();
		System.out.println("Enter the percentage of student 1: ");
		percent1=sc.nextDouble();
		sc.nextLine();
		
		System.out.println("Enter the name of student 2: ");
		std2=sc.nextLine();
		System.out.println("Enter the percentage of student 2: ");
		percent2=sc.nextDouble();
		
		
		System.out.println(highestPercentage(std1, percent1, std2, percent2));

	}

}
