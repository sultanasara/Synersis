package session6;

import java.util.Scanner;

public class FindArea {
	
	public double areaOfCircle(double radius) {
		double pi=3.14;
		return pi* (radius*radius);
	}
	
	public int areaOfRectangle(int l, int b) {
		return l*b;
	}

	public static void main(String[] args) {
		
		FindArea area=new FindArea();
		int x=12;
		int y=13;
		System.out.println("Area of circle: "+ area.areaOfCircle(13));
		System.out.println("Area of rectangle: "+area.areaOfRectangle(x, y));
		
	}

}
