package sessionsprogram;

abstract class Payment{
	double amount;
	
	public Payment(double amount) {
		this.amount = amount;
	}
	
	abstract void pay();
	
	public void printReceipt() {
		pay();
		System.out.println("Payment Successful !!!");
	}
}

class UpiPayment extends Payment{
	
	public UpiPayment(double amount) {
		super(amount);
	}

	@Override
	void pay() {
		System.out.println(amount+" is paid successfully using UPI Payment...");
	}
}


class CardPayment extends Payment{

	public CardPayment(double amount) {
		super(amount);
	}

	@Override
	void pay() {
		System.out.println(amount+" is paid via Card Payment !!");
	}
}


public class PaymentTest {

	public static void main(String[] args) {
		Payment p= new UpiPayment(3000);
		Payment p1=new CardPayment(1500);
		
		p.printReceipt();
		System.out.println("----------");
		p1.printReceipt();
	}

}
