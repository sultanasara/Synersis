package day9.collectortask;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo {

	public static void main(String[] args) {
		List<Integer> l= List.of(21,43,54,75,87);
		boolean b=l.stream().sorted()
				.anyMatch(e -> e==54 || e==75);
		System.out.println(b);
		
		boolean c=l.stream().sorted()
				.allMatch(e -> e==87);
		System.out.println(c);
		
		System.out.println("======================");
		l.stream()
		.sorted()
		.filter(e -> e>50)
		.collect(Collectors.toList())
		.forEach(System.out::println);
		
		System.out.println("------------------");
		Map<Integer, Integer> map=l.stream()
		.sorted()
		.filter(e -> e>50)
		.collect(Collectors.toMap(e -> e, e -> e+1));
		System.out.println(map);
	}

}
