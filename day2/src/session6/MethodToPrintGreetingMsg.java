package session6;

import java.util.jar.Attributes.Name;

public class MethodToPrintGreetingMsg {

	public static void greet() {
		System.out.println("Good Morning, hope you are doing well !!!!");
	}
	
	public void name() {
		System.out.println("I am Mercy madhurima");
	}
	public static void main(String[] args) {
		greet();
		MethodToPrintGreetingMsg msg= new MethodToPrintGreetingMsg();
		msg.name();
	}

}
