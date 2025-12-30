package com.stream;

import java.util.List;
import java.util.Optional;

public class Student {
	
	public static void main(String[] args) {
		List<Integer> marks = List.of(35, 78, 90, 45, 78, 88, 60);
		
		/// count of stds passed 
		long l=marks.stream().filter(m -> m>=40)
		.distinct()
		.sorted()
		.count();
		System.out.println(l);
		
		
		List<Integer> orders = List.of(500, 1200, 3000, 700, 4500, 800);
		orders.stream().skip(2).filter(o -> o>1000)
		.sorted()
		.forEach(System.out::println);
		
		Optional<Integer> c=orders.stream()
		.filter( o1 -> o1>2000)
		.findFirst();
		System.out.println(c);
		
		boolean b=orders.stream()
		.anyMatch(o2 -> o2>4000);
		System.out.println(b);
		
		boolean d=marks.stream()
				.allMatch(m1 -> m1>=40);
		System.out.println(d);
	}

}
