package session4;

import java.util.Scanner;

public class SumOfGivenNumRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m,n;
		System.out.println("Enter M and N values to find the sum b/w them: ");
		m=sc.nextInt();
		n=sc.nextInt();
		
		int sum=0;
		
		///since the cond is m<n so if the user enters 20<10 condn fails,
		/// to avoid that vcan use while also to swap the number and perform operation
		/// else v ll get 0 as sum;
		/// 
		/// while(m>n){
		/// 	int temp=m;
		/// 	m=n;
		/// 	n=temp;
		/// }  this will swap the positions and the condn will satisfies
		for (int i = m+1; i < n; i++) {
			sum+=i;
		}
		System.out.println("Sum of given range is: "+ sum);
		
	}

}
