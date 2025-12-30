package interfaces;

class Book{
	
	private int bookid;
	private String title;
	private double price;
	
	public Book() {
		super();
	}

	public Book(int bookid) {
		super();
		this.bookid = bookid;
	}

	public Book(int bookid, String title, double price) {
		super();
		this.bookid = bookid;
		this.title = title;
		this.price = price;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getBookid() {
		return bookid;
	}

	@Override
	public String toString() {
		return "Book [bookid=" + bookid + ", title=" + title + ", price=" + price + "]";
	}
	
	
}


public class BookDetails {

	public static void main(String[] args) {
		Book b=new Book();
		System.out.println(b);
		
		System.out.println("====================");
		
		Book b1=new Book(101);
		b1.setTitle("Wings Of Fire !!!");
		b1.setPrice(599.0);
		System.out.println(b1);

	}

}
