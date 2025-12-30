package com.stream;

import java.util.Comparator;
import java.util.List;

public class Emp2 {
	String name;
	String dept;
	int sal;
	public Emp2(String name, String dept, int sal) {
		super();
		this.name = name;
		this.dept = dept;
		this.sal = sal;
	}
	 public static void main(String[] args) {
		List<Emp2> l=List.of(
			    new Emp2("Alice", "IT", 60000),
			    new Emp2("Bob", "HR", 40000),
			    new Emp2("Charlie", "IT", 75000),
			    new Emp2("David", "HR", 50000),
			    new Emp2("Eva", "Finance", 70000));
		
//		.filter(e -> "IT".equals(e.dept))  /// is prefered
		int maxsal=l.stream().filter(s -> s.dept=="IT")
		.mapToInt(s -> s.sal)
		.max()
		.getAsInt();
		
		System.out.println(maxsal);
		
		String name=l.stream().max(Comparator.comparingInt(n->n.sal))
				.map(n->n.name)
				.get();
		System.out.println(name);
	}
}
