package com.objectclasmethod;

import java.util.Objects;

public class Laptop {

	String brand;
	
	public Laptop(String brand) {
		super();
		this.brand = brand;
	}

	@Override
	public String toString() {
		return "Laptop [brand=" + brand + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(brand);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Laptop other = (Laptop) obj;
		return Objects.equals(brand, other.brand);
	}

	public static void main(String[] args) {
		Laptop l= new Laptop("HP");  ///@Laptop000
		Laptop l2=l;  ///Laptop@000
		
//		case-1
		System.out.println(l);
		System.out.println(l2);
		System.out.println(l==l2); //true for case-1
		System.out.println(l.equals(l2));  ///true for case-1    without overriding
		int h1=l.hashCode();
		int h2=l2.hashCode();
		System.out.println(h1==h2); ///true
		
		System.out.println("===================");
	
//		case-2
		Laptop s= new Laptop("Dell");  ///ex: Laptop@1234
		Laptop s2= new Laptop("Dell"); ///ex: Laptop@5678
		
		System.out.println(s);
		System.out.println(s2);
		System.out.println(s==s2); ///false (address-wise)
		System.out.println(s.equals(s2));  ///true [content-wise comparison] with overriding
		System.out.println(s.hashCode()	==	s2.hashCode()); ///true
		
//		so after overriding is is comparing based on content since it has been downcasted and object is supermost class
//		thats the reason v r getting true
//		if v dont override equals() then it will compare the reference object similar to == operator
//		with overriding it compares states of 2 objs means values
//		*** if the hashcode for 2 objs r same , then equals() will return true    [````after overrriding```]
//		if hashcode is different then it will return false 
		
	}
}
