package sample;

interface Trackable{
	
	void trackOrder();
}

//*******************************

abstract class Order {
	int orderid;
	double amnt;
	public Order(int orderid, double amnt) {
		super();
		this.orderid = orderid;
		this.amnt = amnt;
	}
	
	abstract void processOrder();
	
	void printInvoice() {
		System.out.println("Order-Id: "+orderid+"\nAmount: "+amnt);
		processOrder();
	}
	
}
