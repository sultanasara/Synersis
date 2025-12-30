package sessionsprogram;

class BankAccount{
	private long acno;
	private double bal;
	
	public void setAccountNumber(long a) {
		if(a>0)
			acno=a;
		else
			System.out.println("Enter a valid account number");
	}
	
	public void deposit(double amnt) {
		if(amnt>0) {
			bal+=amnt;
			System.out.println(amnt+ " is deposited successfully...");
		}
		else
			System.out.println("Enter a valid amount to deposit");
	}
	
	public void withdraw(double amnt) {
		if(amnt>0 ) {
			if(amnt<=bal) {
				bal-=amnt;
				System.out.println(amnt+ " is withdrawn successfully !!!!");
			}
			else
				System.out.println("does not have sufficient balance...");
		}
		else
			System.out.println("Enter a valid amount");
			
	}

	public void getBal() {
		System.out.println("Available Balance is : "+bal);
	}

	public long getAcno() {
		return acno;
	}
	
	
}

public class BankTest {

	public static void main(String[] args) {
		BankAccount b= new BankAccount();
		b.setAccountNumber(319076421);
		b.getBal();
		System.out.println(b.getAcno());
		b.getBal();
		System.out.println("==============");
		b.deposit(500);
		b.getBal();
		b.withdraw(500);
		System.out.println("--------------------");
		b.deposit(3000);
		b.getBal();
		b.withdraw(200);
	}

}
