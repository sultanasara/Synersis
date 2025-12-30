package day3;

public class Appv1 {
	public void feature1() {
		System.out.println("Oldest");
	}
}

class Appv2 extends Appv1{
	public void feature2() {
		System.out.println("New Features added !!!");
	}
	
	public void feature1() {
		System.out.println("Updated features...");
	}
}
