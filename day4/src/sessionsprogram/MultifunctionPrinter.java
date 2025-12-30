package sessionsprogram;

interface Printable{
	void print();
	
	default void status() {
		System.out.println("Printable Status");
	}
}

//888888888888888888

interface Scannable{
	void scan();
	
	default void status() {
		System.out.println("Scannable status");
	}
}
public class MultifunctionPrinter implements Printable, Scannable {

	public static void main(String[] args) {
		Printable p= new MultifunctionPrinter();
		Scannable s= new MultifunctionPrinter();
		
		p.print();
		p.status();
		
		System.out.println("-------------------------");
		
		s.scan();
		s.status();
	}

	@Override
	public void scan() {
		System.out.println("scanning documents");
		
	}

	@Override
	public void print() {
		System.out.println("printing documents");
	}

	@Override
	public void status() {
		Printable.super.status();
		Scannable.super.status();
	}

	
//	To specify which interface method you want

}
