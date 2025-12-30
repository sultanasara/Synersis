package com.nestedcollection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class NestedCollection {
	public static void main(String[] args) {
		List<List> l= new ArrayList<List>();
		l.add(List.of(2,4,6));
		l.add(List.of(3,6,9));
		l.add(l);
		
		for (List list : l) {
			System.out.println(list);
		}
		
		System.out.println("==============");
		
		for (List list : l) {
			for (List obj : l) {
				System.out.print(obj+" ");
			}
			System.out.println();
		}
//		set(list)
		
		System.out.println();
		System.out.println("---- list n set in map -----");
		Map<List<String>, Set<Integer>> marks= new HashMap<List<String>, Set<Integer>>();
		marks.put(List.of("Maths","Physics","Chemistry"), Set.of(45,35,85));
		marks.put(List.of("Botany","Zoology","Chemistry"), Set.of(89,59,15));
		
		System.out.println(marks);
		System.out.println("We can iterate normal map using entryset and foreach");
		Map<String, Integer> map = Map.of(
			    "Laptop", 60000,
			    "Mouse", 500,
			    "Phone", 30000);

			map.forEach((key, value) ->
			    System.out.println(key + " : " + value));

		
	}
}
