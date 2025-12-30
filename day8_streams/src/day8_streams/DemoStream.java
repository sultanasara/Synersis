package day8_streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class DemoStream {
	public static void main(String[] args) {
		ArrayList<Integer> a= new ArrayList<Integer>();
		a.add(12);
		a.add(24);
		a.add(36);
		a.add(60);
		
		System.out.println(a.getClass());
		Stream ref= a.stream();   /// to convert collection to stream use stream()
		System.out.println(ref);
		
		int arr[]= {1,2,3,4,5};
		
		Stream s=Stream.of(arr);  /// from array to stream conversion (but not whole array it will convert)
//		System.out.println(arr.getClass());
		System.out.println(s);  ///fullyqualified clASSNAME
		s.sorted().forEach(System.out::println);
		
		int a1[]= {22,33,44,55,66};
//		Stream st=(Stream) Arrays.stream(a1);
//		Stream d=(Stream) Arrays.stream(a1);
//		d.sorted().forEach(System.out::println); error
		
		Arrays.stream(a1);
//		Arrays.stream(a1).sorted().forEach(System.out::println);
//
//		System.out.println("================");
//		Stream s3= Stream.of("Qwerty",12.3,false,34);
//		
//		s3.forEach(System.out::println);
		
		
	}
}
	