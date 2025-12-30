package com.objectclasmethod;

public class Rectangle {

	int length;
	float breadth;
	
	public Rectangle(int length, float breadth) {
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	public String toString() {
		return "Length is: "+this.length+"\nBreadth is : "+this.breadth;
	}
	
	public static void main(String[] args) {
		Rectangle r= new Rectangle(12, 3.45f);
//		System.out.println(r);   before tostring: com.objectclasmethod.Rectangle@24d46ca6
		System.out.println(r);
		System.out.println(r.hashCode());
		System.out.println(r.getClass());  ///fully qualified name 	
	}

}
