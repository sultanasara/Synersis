package activity;

public class Ball {
	double radius;

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}
}

class BB extends Ball{
	String game="Basket";
}
class Tennis extends Ball{
	String game="Tennis";
}
