package com.stream;

import java.util.Comparator;
import java.util.List;

public class Emp1 {
	String name;
	int age;
	int sal;
	public Emp1(String name, int age, int sal) {
		super();
		this.name = name;
		this.age = age;
		this.sal = sal;
	}
	
	public static void main(String[] args) {
		List<Emp1> emp= List.of(
				new Emp1("Alice", 25, 40000),
				new Emp1("Bob", 30, 60000),
			    new Emp1("Charlie", 28, 50000),
			    new Emp1("David", 35, 60000),
			    new Emp1("Eva", 22, 30000));
		
//		int max=emp.stream().filter(e -> e.age>25)
//		.filter(e -> e.sal).max().map(e -> e.name);
		
		
		/// highest salary
		int max= emp.stream().filter(e -> e.age>25)
				.mapToInt(e -> e.sal)
				.max()
				.getAsInt();  /// since this max() returns value in optionalInt 
		System.out.println(max);
		
		/// average salary
		double d=emp.stream().filter(e->e.age>25)
				.mapToInt(e1->e1.sal)
				.average()
				.getAsDouble();
		System.out.println(d);
		
		
		/// highest salary employee name ?
		/// since cant use mapToInt().max(),,,,,, v should use map(Comparator)
		/// 
		 String name =emp.stream().filter(e2 -> e2.age>25)
				 .max(Comparator.comparingInt(e2 -> e2.sal))
				 .map(e2 -> e2.name)   
				 .orElse("No employee");
		 
		 System.out.println("highest salary is of: "+ name );
		 
		 
		 /// case-2
		 /// 
		 String n= emp.stream().filter( s-> s.age>25)
				 .sorted((a,b)->b.sal-a.sal)   ///return highest sal first
				 .map(s -> s.name)
				 .findFirst()   /// returns only first elemnt 
				 .orElse("no emp");
		 System.out.println("-------" +n);
		 
		 Emp1 r=emp.stream().filter( r1 ->r1.age>25)
				 .reduce((x,y) -> x.sal>y.sal? x: y)
				 .get();
		 
		 System.out.println(r.name);///not reliable
	}
}
