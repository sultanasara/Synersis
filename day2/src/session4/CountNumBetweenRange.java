package session4;

import java.util.Scanner;

public class CountNumBetweenRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter M and N value to get the count between them: ");
		int a, b;
		a=sc.nextInt();
		b=sc.nextInt();
		int count=0;
//		for (a+=1 ; a<b ; a++) {
//			count++;
//		}
//		System.out.println("count is : "+ count);  // this will work when m<n
//		....so better apply if condn also
		
		
		if(a<b) {
			for (int i=a+1; i < b; i++) {
				count++;
			}
			System.out.println("Count is : "+ count);
		}else {
			for (int i=b+1 ; i<a ; i++) {
				count++;
			}
			System.out.println("COunt is: "+count);
		}
	}

}
