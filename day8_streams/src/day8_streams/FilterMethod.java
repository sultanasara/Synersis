package day8_streams;

import java.util.Arrays;

public class FilterMethod {

	public static void main(String[] args) {
		int[] arr= {12,16,18,25,43,1};
		System.out.println(arr);
		
		/// this arrays.stream() does not change permanently to stream so v have to continue in a single line
		Arrays.stream(arr)
		.filter(e-> e%2==0)
		.forEach(System.out::println);
		
		System.out.println("============");
		Arrays.stream(arr).sorted().forEach(System.out::println);
	}

}
