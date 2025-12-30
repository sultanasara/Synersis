package activity;

public class Bag {
	Ball b;
	
	public void addBall(Ball b) {
		this.b=b;
		System.out.println("Ball is added in the bag");
	}
	
	public void removeBall(Ball b) {
		this.b=null;
		System.out.println("Ball is removed from the bag...");
	}
	
	public boolean isBagEmpty() {
		return b==null;
	}
}
