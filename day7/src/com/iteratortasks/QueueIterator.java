package com.iteratortasks;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueIterator {

	public static void main(String[] args) {
		Queue<String> q= new PriorityQueue<String>();
		q.add("Apple");
		q.add("Grapes");
		q.add("Mango");
		q.add("Apple");
//		q.addAll(q);
//		addAll() is does not work
		System.out.println("Before adding duplicates: "+q);
//		for (String s : q) {
//			q.add(s);
//		}
//		System.out.println("After adding duplicates: "+q);
		
		Iterator< String> itr= q.iterator();
		while(itr.hasNext())
			System.out.println(itr.next());
	}

}
