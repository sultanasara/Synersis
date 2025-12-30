package com.comparabletasks;

import java.util.ArrayList;
import java.util.Arrays;

public class StudentDriver {

	public static void main(String[] args) {
		
		Student s1=new Student("John", 56, 101);
		Student s2=new Student("King", 99, 103);
		Student s3=new Student("Adam", 88, 106);
		Student s4=new Student("Mercury", 78, 104);
		Student s5=new Student("Jupiter", 48, 102);
		
//		System.out.println(Arrays.asList(s1,s2,s3));
		Student std[]= {s1,s2,s3,s4,s5};
//		System.out.println(std);
		Arrays.sort(std);
		
		for (Student student : std) {
			System.out.println(student);
		}		
	}

}
