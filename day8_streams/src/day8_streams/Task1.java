package day8_streams;

import java.util.ArrayList;
import java.util.Arrays;

public class Task1 {

	public static void main(String[] args) {
		ArrayList a= new ArrayList();
		a.add(21);
		a.add("Mercy");
		a.add("Sara");
		a.add(100);
		a.add(12);
		a.add(25);
		
		int []arr= {1,6,8,4,9,2,3,5};
		
		///imperative approach or traditiional approach
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]%2==0)
				System.out.println(arr[i]+" is even.");
		}
		
		///stream / functional approach
		Arrays.stream(arr).sorted().filter(e-> e%2==0).forEach(System.out::println);
//		Arrays.stream(arr).sorted().filter(e-> e%2==0).iterate();
//		Arrays.stream(arr).filter(e-> e%2==0).mapToLong(null).forEach(System.out::println);
		
		
	}

}
