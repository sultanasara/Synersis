package com.listiteratortasks;

import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class ListIteratorDemo {

	public static void main(String[] args) {
		List<Float> l= new Vector<Float>();
		l.add(1.23f);
		l.add(2.14f);
		l.addAll(l);
		
		ListIterator<Float> t= l.listIterator();
		while (t.hasNext()) {
			System.out.println(t.next());
			
		}
		System.out.println("===================");
		
		while(t.hasPrevious())
			System.out.println(t.previous());
	}
//	list iterator is only supported for list not to other collections
//	addAll() is also not supported for every collection or classes
}
