package com.iteratortasks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorTask {
	public static void main(String[] args) {
		List<Object> l= new ArrayList<Object>();
		l.add("Qwerty");
		l.add(12);
		l.add(2.3f);
		l.add(true);
		
		System.out.println(l);
		Iterator<Object> itr= l.iterator();
		while(itr.hasNext())
			System.out.println(itr.next());
		
	
	}
}
