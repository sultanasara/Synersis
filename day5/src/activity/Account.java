package activity;

public class Account {
	
	private String account_holder_name;
	private long acNo;
	private double bal;
	
	public Account(String account_holder_name, long acNo, double bal) {
		super();
		this.account_holder_name = account_holder_name;
		this.acNo = acNo;
		this.bal = bal;
	}
	
	public String getAccount_holder_name() {
		return account_holder_name;
	}
	
	public void setAccount_holder_name(String account_holder_name) {
		this.account_holder_name = account_holder_name;
	}
	
	public double getBal() {
		return bal;
	}
	
	public void setBal(double bal) {
		this.bal = bal;
	}
	
	public long getAcNo() {
		return acNo;
	}
	
	
	
	@Override
	public String toString() {
		return "Account [account_holder_name=" + account_holder_name + ", acNo=" + acNo + ", bal=" + bal + "]";
	}

	public void accountDetails() {
		System.out.println(toString());
	}
}

class Branch{
	
	private Account ac;  //lazy instantiation for this account 
	private String mgr_name;
	private String ifsc;  
	
	public Branch(String mgr_name, String ifsc) {
		this.mgr_name = mgr_name;
		this.ifsc = ifsc;
	}

	public String getMgr_name() {
		return mgr_name;
	}

	public void setMgr_name(String mgr_name) {
		this.mgr_name = mgr_name;
	}

	public String getIfsc() {
		return ifsc;
	}
	
	public void createAccount(String holder, long acNo, double bal) {
		ac=new Account(holder, acNo, bal);
		System.out.println("Account is created successfully !!!");
	}
	
	@Override
	public String toString() {
		return "Branch [ac=" + ac + ", mgr_name=" + mgr_name + ", ifsc=" + ifsc + "]";
	}

	public void branchAttribute() {
		System.out.println(toString());
	}
}
