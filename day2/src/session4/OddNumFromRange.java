package session4;

import java.util.Iterator;
import java.util.Scanner;

public class OddNumFromRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter M & N values: ");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		for (  ; m<=n; m++) {
			if(m%2!=0)
				System.out.println(m+ " is an odd number");
		}
	}

}
