package sample;

import java.util.HashMap;
import java.util.Map;

public class MapExample {

	public static void main(String[] args) {
		Map<Integer, String> map= new HashMap<Integer, String>();
		map.put(1, "Apple");
		map.put(2, "Orange");
		map.put(3, "Mango");
		
		System.out.println(map);
		System.out.println(map.get(2));
//		System.out.println(map.get("Apple"));   takes only key
	}

}
