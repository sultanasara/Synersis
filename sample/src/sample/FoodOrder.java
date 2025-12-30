package sample;
interface Discountable{
	
	void applyDiscount();
	
}


public abstract class FoodOrder {
	
	private int orderid;
	private double amnt;
	
	public FoodOrder(int orderid, double amnt) {
		super();
		this.orderid = orderid;
		this.amnt = amnt;
	}

	public double getAmnt() {
		return amnt;
	}
	
	
	public int getOrderid() {
		return orderid;
	}

	abstract void calculateTotal();
}


