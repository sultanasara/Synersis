package interfaces;

class Account{
	
	public final String name="Mercy";
	private long acno;
	private double bal;
	
	public Account(){
		super();
	}

	public Account(long acno, double bal) {
		super();
		this.acno = acno;
		this.bal = bal;
	}

	public Account(long acno) {
		super();
		this.acno = acno;
	}

	public Account(double bal) {
		super();
		this.bal = bal;
	}

	public String getName() {
		return name;
	}

	public long getAcno() {
		return acno;
	}

	public double getBal() {
		return bal;
	}

	public void setAcno(long acno) {
		this.acno = acno;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}
}

public class TestAccount {

	public static void main(String[] args) {
		Account a= new Account();
		System.out.println(a.name == a.getName());
		a.setAcno(316054321);
		System.out.println(a.getAcno());
		a.setBal(2000);
		System.out.println("Balance: "+a.getBal());
	}

}
