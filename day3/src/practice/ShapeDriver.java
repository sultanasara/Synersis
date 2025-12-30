package practice;

abstract class Shape{

	public Shape() {
		System.out.println("Shape Created ..");
	}
	
	abstract void area();
	
}
//*******

class Area extends Shape{
	double radius;
	
	
	public Area(double radius) {
		this.radius = radius;
	}


	@Override
	void area() {
		System.out.println("Area of circle is: "+ radius*radius);
	}
	
}
public class ShapeDriver {

	public static void main(String[] args) {
		Area a= new Area(12);
		a.area();

	}

}
