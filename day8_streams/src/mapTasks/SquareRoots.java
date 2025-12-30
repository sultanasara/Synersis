package mapTasks;

import java.util.List;

public class SquareRoots {

	public static void main(String[] args) {
		List<Integer> l=List.of(1,2,3,4,5);
		l.stream().map(e -> e*e)
		.filter(e -> e>15)
		.sorted()
		.toList()
		.forEach(System.out::println);
	}

}
