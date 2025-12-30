package day3;

class Processor extends Laptop{
	String generation;
	String color;
	
	public void displayAttributes() {
		System.out.println("Generation: "+generation + " Color: "+color);
	}
	
	public static void main(String[] args) {
		Processor p=new Processor();
		
		p.brand="DELL";
		p.mrp=699999;
		p.generation="core i7";
		p.color="Silver"; 
		
		System.out.println("Calling with child class reference...");
		p.displayAttributes();
		
		System.out.println("==============");
		System.out.println("Calling with parent class reference....");
		Laptop l=new Laptop();
		l.displayAttributes();
	}
}
