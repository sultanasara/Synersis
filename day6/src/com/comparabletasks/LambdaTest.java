package com.comparabletasks;

interface ComputeInterface{
	int compute(int a, int b);
}

interface Greet{
	void display(String name);
}

public class LambdaTest {

	public static void main(String[] args) {
		ComputeInterface add,sub;
		
		add=(x,y)->{return x+y ;};
		System.out.println(add.compute(20, 20));
		
		sub=(x,y) -> {return (x-y); };
		System.out.println(sub.compute(50, 20));
		
		Greet g;
		g=(n)-> System.out.println("Hello, Christmas "+n+"!!!");
		g.display("Mercy");

	}
}
