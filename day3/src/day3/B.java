package day3;

public class B extends A{
	String edu="B.tech";
	int year=2025;
	
	public static void main(String[] args) {
		B b=new B();
		b.display();
		System.out.println("Details:\n "+ "Name: " +b.name + "\n PhoneNo: "+b.number+"\n Qualification: "+b.edu+"\n YOP: "+b.year);
	}

}
