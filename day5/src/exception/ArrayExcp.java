package exception;

import java.util.Scanner;

public class ArrayExcp {

	public static void main(String[] args) {
		int [] a= {12,32,45,63,2};
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the index: ");
		int ind=sc.nextInt();
		
		try {
			System.out.println(a[ind]);   ///if 1st stmt is not handled then it will throw exception , since it doesnt move to next stmt
			System.out.println(a[ind]/0);
			System.out.println("hello");   // this will not get executed since controller moves to catch and wont come back
		} 
		catch (ArithmeticException e) {
			System.out.println("Can't divide with zero..");
			System.out.println(e.getMessage());
			System.out.println(e.getStackTrace());
			System.out.println("=======================================");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Please select the index in given range [0-4]...");
			System.out.println(e.getStackTrace());
		} finally {
			System.out.println("Normal execution continues!!");
		}
		
//		optimized way: use parent class exception instead of 2 catch blocks.
//		catch (Exception e) {
//			System.out.println("Handled !!");
//		}	
	}
}
//first specilaized catch block then bottom generalized catch block otherwise errror....
