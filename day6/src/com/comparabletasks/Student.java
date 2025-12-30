package com.comparabletasks;

import java.util.Objects;

public class Student implements Comparable<Student>{
	
	String name;
	int marks;
	int roll;
	public Student(String name, int marks, int roll) {
		super();
		this.name = name;
		this.marks = marks;
		this.roll = roll;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + ", roll=" + roll + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(marks, name, roll);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return marks == other.marks && Objects.equals(name, other.name) && roll == other.roll;
	}
	
	
//	@Override
//	public int compareTo(Student o) {
//		Student s=(Student) o; //downcast to student obj
//		if(this.marks > s.marks)
//			return 1;
//		else if(this.marks < s.marks)
//			return -1;
//		else
//			return 0;
//	}
	
	@Override
	public int compareTo(Student o) {
		Student s=(Student) o; //downcast to student obj
		if(this.roll > s.roll)
			return 1;
		else if(this.roll < s.roll)
			return -1;
		else
			return 0;
	}

}
