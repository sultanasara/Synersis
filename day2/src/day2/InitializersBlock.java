package day2;

public class InitializersBlock {

	 int a;
	 int b=20;
	 
	  {
		 // main(null);  //// stack overflow exception
		 System.out.println("greetings");
	 }
	 public static void main(String[] args) {
		 System.out.println("Welcome");
		InitializersBlock block= new InitializersBlock();
		System.out.println(block.a);
		
		System.out.println("After creation of object non-static initializers block will be executed...");
		
		InitializersBlock b=new InitializersBlock();
		System.out.println("from 2nd obj creation: "+ b.b);
		
	}

}
