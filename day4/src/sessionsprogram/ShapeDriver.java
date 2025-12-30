package sessionsprogram;

abstract class Shape{
	abstract void draw();
}

class Rectangle extends Shape{

	@Override
	void draw() {
		System.out.println("drawing rectangle...");
	}
	
}

class Circle extends Shape{

	@Override
	void draw() {
	System.out.println("drawing circle..");
	}
	
	public void driver() {
		System.out.println("Driver method from circle...");
	}
	
}

public class ShapeDriver {

	public static void main(String[] args) {
		Circle c=new Circle();
		c.draw();
		c.driver();
		
		Rectangle r=new Rectangle();
		r.draw();
	}

}
