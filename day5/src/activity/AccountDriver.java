package activity;

public class AccountDriver {

	public static void main(String[] args) {
		Branch b=new Branch("John", "IFSC03031");
		
		b.createAccount("King", 3030104501l, 10000000);
		
		b.branchAttribute();
		
	}

}
