package day8_streams;

import java.util.Arrays;
import java.util.List;

public class EmpDriver {

	public static void main(String[] args) {
		Employee e[]= {new Employee("Roshan", 23, 64000),
				new Employee("Bhanu", 22, 45000),
				new Employee("Pradeep", 18, 24000)};
		
		
		/// filtering sal >40000 ans showing the name in sorted order
//		Arrays.stream(e).filter(e1 -> e1.sal>40000)
//		.filter(e1-> e1.age>20)
//		.map(e1-> e1.name)
//		.sorted()   ///here sorting based on alphabets
//		.toList()
//		.forEach(System.out::println);
		
		/// 10% increment
		Arrays.stream(e).map(p -> p.sal+(p.sal*0.10)).forEach(System.out::println);
		
		
		System.out.println("--------------------------------------");
//		converting this obj to list
		Employee emp[]= {new Employee("Roshan", 23, 54000),
				new Employee("Bhanu", 22, 25000),
				new Employee("Pradeep", 18, 24000)};
//		List l= Arrays.toList(emp);
		Arrays.stream(emp).filter(p -> p.sal<50000).map(p -> p.name).forEach(System.out::println);	
	}

}
