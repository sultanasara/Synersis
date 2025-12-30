package mapTasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class M3 {

	public static void main(String[] args) {
		int a[]= {2,6,54,3,12};
		
//		int sum =Arrays.stream(a)
//		.reduce(0, (x,y) -> x+y);		
//		System.out.println(sum);
		
//		int max=Arrays.stream(a)
//				.filter((x,y) -> {x>y?x:y})
//				.forEach(System.out::println);
		
		List<Integer> l=List.of(1,5,6,2,35,6,60,75);
		long c=l.stream().sorted()
		.count();
//		System.out.println(c);
		
		
		l.stream().sorted()
		.skip(4)
		.forEach(System.out::println);;
				
	}

}
