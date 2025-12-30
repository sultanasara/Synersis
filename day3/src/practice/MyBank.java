package practice;

 abstract class Bank{
	 
		double bal;
		
		abstract void withdraw(double amnt);
		abstract void deposit(double amnt);
		abstract void checkBalance();

}
public class MyBank extends Bank{


	@Override
	void withdraw(double amnt) {
		bal=bal-amnt;
		System.out.println(amnt +" Amount has been withdrawn successfully " );
	}

	@Override
	void deposit(double amnt) {
		bal=bal+amnt;
		System.out.println(amnt+" is deposited successfully !!!");
	}

	@Override
	void checkBalance() {
		System.out.println("available balance is: "+bal);
		
	}
	
	
	public static void main(String[] args) {
		MyBank b=new MyBank();
		b.withdraw(1250);
		b.deposit(1000);
		b.checkBalance();

	}
}
