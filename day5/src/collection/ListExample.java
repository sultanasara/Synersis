package collection;

import java.util.ArrayList;
import java.util.List;

public class ListExample {

	public static void main(String[] args) {
		//AL is growable in nature, it can accept repeated, duplicate and null values
//		****** so when we add null values and use foreach for iteration then v will get error
		
		List<Integer> c= new ArrayList<Integer>();
		c.add(10);
		c.add(30);
		List<Integer> l= new ArrayList<Integer>();
		l.add(12);
		l.add(24);
		l.add(36);
		l.add(48);
		l.add(null);
		l.addAll(c);
		
		System.out.println(l);
		System.out.println("================");
		System.out.println(l.get(2) +"---index-4---"+l.get(5));
		System.out.println("-----------------");
		
		System.out.println("using for loop: ");
		for (int i = 0; i < l.size()-1; i++) {
			System.out.println(l.get(i));
		}
		System.out.println("______________________");
//		for(int a: l)
//			System.out.println(a);
		
		
		System.out.println("---------");
		l.set(5, 60);  ///update the value at the particular index
		System.out.println("List after adding element: "+l);
		System.out.println("----------------");
		l.remove(4);
		System.out.println(l);
		
		l.addAll(c);
		System.out.println("remove all---> before "+l);
		l.removeAll(c);
		System.out.println("After removeAll(): "+l);
	}

}
