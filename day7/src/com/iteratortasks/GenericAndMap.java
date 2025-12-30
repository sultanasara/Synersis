package com.iteratortasks;

import java.util.HashMap;
import java.util.Map;

public class GenericAndMap {

	public static void main(String[] args) {
		Map<Integer, Object> m= new HashMap<Integer, Object>();
		m.put(101, "Mercy");
		m.put(102, "Sara");
		m.put(111, true);
		System.out.println(m);
		
//		m.putAll(m);   here its not duplicating since values can be duplicated but keys cant, so it will overide the values of the associated key
//		System.out.println(m);
		System.out.println(m.get(101));
		System.out.println(m.entrySet());  ///returns whole set 
		System.out.println(m.keySet()); ///returns set of keys
		
		/// insertion order is not maintained, cant duplicate keys but can update the values, if v try to duplicate the key, it will 
		/// override/update just the value.
	}

}
