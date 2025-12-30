package exception;

import java.util.Scanner;

class NotEligible extends Exception{
	
	public NotEligible(String s) {
		super(s);
	}
	
	
}
public class CustomException {

	public static void main(String[] args) throws NotEligible {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter age: ");
		int a=sc.nextInt();
		
		try {
			if(a<18)
				throw new NotEligible("Not eligible..wait for some time....!!!");
			else if(a>=45)
				throw new NotEligible("It's too LATE !!!");
			else
				System.out.println("Proceed ...!!!");
			
		} catch (NotEligible n) {
			System.out.println(n);  /// String defined in constructor is going to show...
		}
		
		
//		********************
//		another way is to add throws declaration instead of try n catch 
		System.out.println("Enter passout year: ");
		int p=sc.nextInt();

			if(p==2024 || p==2025)
				throw new NotEligible("you r eligible!!");
			else
				throw new NotEligible("u r not eligible..");
		
	}

}
