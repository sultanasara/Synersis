package com.iteratortasks;

import java.util.HashSet;
import java.util.Set;

public class SetIterator {
	public static void main(String[] args) {
		Set<Object> s= new HashSet<Object>();
		s.add("Qwerty");
		s.add("Hello");
		s.add(12);
		s.add(12.3f);
		
		System.out.println("Before adding duplicates: "+s);
		
		for (Object o : s) {
			s.add(o);
		}
		System.out.println(s);
		
		System.out.println(s.remove(12));
		System.out.println(s);
		
		//removeall is not present in hashset but in set it is present  s.removeAll(s);
		//insertion order is not maintained
//		duplicates r not allowed, although it will not give error but not show duplicates
	}
}
