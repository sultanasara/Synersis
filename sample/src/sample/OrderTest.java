package sample;

class OnlineOrder extends Order implements Trackable{
	double deliverycharge;
	
	public OnlineOrder(int orderid, double amnt, double del) {
		super(orderid, amnt);
		deliverycharge=del;
	}

	@Override
	public void trackOrder() {
		System.out.println("Tracking order .....");
	}

	@Override
	void processOrder() {
		System.out.println("Total amount including delivery charges: "+(deliverycharge+amnt));
	}	
}


class StorePickupOrder extends Order{

	public StorePickupOrder(int orderid, double amnt) {
		super(orderid, amnt);
	}

	@Override
	void processOrder() {
		System.out.println("Order is under process and total amount is: "+amnt);
	}
	
}


public class OrderTest {

	public static void main(String[] args) {
		Order o1=new OnlineOrder(101, 350, 50);
		Order o2=new StorePickupOrder(202, 200);
		
		o1.printInvoice();
		o1.processOrder();
		System.out.println("----------------------------");
		o2.printInvoice();
		o2.processOrder();
		
	}

}
