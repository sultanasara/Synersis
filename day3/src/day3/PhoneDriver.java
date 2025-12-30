package day3;

public class PhoneDriver extends Phone{
	double price;
	String color;
	
	public static void main(String[] args) {
		PhoneDriver d=new PhoneDriver();
		d.brand="VIVO";
		d.ram="6GB";
		d.price=16999.00;
		d.color="Blue";
		
		d.display();
		System.out.println("From Driver Class: ");
		System.out.println("Brand: "+d.brand + "\n RAM: "+d.ram+"\n Price: "+d.price+"\n Color: "+d.color);
	}
}
