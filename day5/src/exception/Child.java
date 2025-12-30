package exception;

class Parent{
	int p=20;
	public void show() {
		System.out.println("from A");
	}
}
public class Child extends Parent{
	int c=50;
	public void show() {
		System.out.println("from B");
	}
}

//Methods are resolved at runtime

//Variables are resolved at compile time
//“In Java, variables are resolved by reference type, methods by object type.”