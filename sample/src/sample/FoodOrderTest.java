package sample;
class OnlineFoodOrder extends FoodOrder implements Discountable{
	private double deliveryfee;
	
	public OnlineFoodOrder(int orderid, double amnt, double fee) {
		super(orderid, amnt);
		deliveryfee=fee;
	}

	@Override
	void calculateTotal() {
//		System.out.println("Total Bill: "+(super.getAmnt()+deliveryfee));
		System.out.println("Total Bill(includes delivery fee): "+(getAmnt()+deliveryfee));
		
	}

	@Override
	public void applyDiscount() {
		System.out.println("Discount Applied !!!");
	}
	
}

class DineInOrder extends FoodOrder implements Discountable{
	
	private double servicecharge;
	
	public DineInOrder(int orderid, double amnt, double charge) {
		super(orderid, amnt);
		servicecharge=charge;
	}

	public double getServicecharge() {
		return servicecharge;
	}

	@Override
	public void applyDiscount() {
		double amount=getAmnt()-50;
		System.out.println("...After discount, total amount is: "+amount +" !!!!");
	}

	@Override
	void calculateTotal() {
		applyDiscount();
	}
	
}
public class FoodOrderTest {

	public static void main(String[] args) {
		FoodOrder o1=new OnlineFoodOrder(101, 550, 50);
		FoodOrder o2=new DineInOrder(202, 480, 100);
		Discountable d= new DineInOrder(303, 500, 100);
		
		d.applyDiscount();
		o1.calculateTotal();
		System.out.println("----------------------------------------");
		o2.calculateTotal();
	}

}
