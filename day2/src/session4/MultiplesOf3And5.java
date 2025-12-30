package session4;

import java.util.Iterator;
import java.util.Scanner;

public class MultiplesOf3And5 {

	public static void main(String[] args) {
		int m,n;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter M and N numbers: ");
		m=sc.nextInt();
		n=sc.nextInt();
		
		System.out.println(m + " " +n);
		
		for (  ; m<=n; m++) {
			if(m%3==0 && m%5==0)
				System.out.println(m +" is multiple of both 3 and 5 ");
		}
	}
}
