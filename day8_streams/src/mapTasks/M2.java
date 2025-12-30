package mapTasks;

import java.util.List;

public class M2 {
	public static void main(String[] args) {
		List<String> l= List.of("50","45","78");
		
		int z= l.stream()
		.mapToInt(Integer :: parseInt)
		.sorted()
		.sum();   /// to use this sum() first store it into 1 variable and then use sum()
		System.out.println(z);
		
		/// gives sum and convert it into integer using mapToInt
		 
		List<String> t= List.of("10","50","88");
		double d=t.stream()
				.mapToDouble(Double :: parseDouble)
				.sum();
		System.out.println(d);
				
	}
}
