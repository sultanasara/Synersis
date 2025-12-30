package day3;
import day3.Author;
public class Book extends Author{
	String bname;
	double price;
	
	public Book(String bname, double price , String name, int age, String place) {
		super(name, age, place);
		this.bname = bname;
		this.price = price;
	}


	public static void main(String[] args) {
//		Author a= new Author("APJ Abdul Kalam", 55, "Hyderabad");
		Book b= new Book("Wings Of Fire", 1000, "APJ Abdul Kalam", 55, "Hyderabad");
		
		System.out.println("Details: \n"+ " Author-Name: "+b.Aname+"\n Age: "+b.age+"\n Place: "+b.place);
		System.out.println("---------------");
		System.out.println("Book Details: \n"+" Book-Name: "+b.bname+"\n Price: "+b.price);
	}

}
