package com.stream;

import java.util.List;

public class Demo1 {

	public static void main(String[] args) {
		List<Integer> l =List.of(1200, 450, 3000, 800, 1500, 3000);
		l.stream().filter(e -> e>1000)
		.distinct()
		.sorted()
		.forEach(System.out::println);
		
		System.out.println("----------------------------");
		
		List<Integer> salaries = List.of(25000, 40000, 55000, 30000, 55000, 70000);
		salaries.stream().filter(s -> s>=40000)
		.distinct()
		.sorted((a,b) -> b-a)
		.forEach(System.out::println);
	}

}
