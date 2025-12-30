package overriding;

public class Version21 {
	String features="Hey SIRI; TOOGLE; Gesture";
	public void features() {
		System.out.println(features);
	}
}

class Version34 extends Version21{
	String new_features="Improved battery life and picture quality; more expensive ";
	
	public void features() {
		super.features();   //by using this super keyword v can call the overriden method with child reference variable
		System.out.println(new_features);
	}
}

