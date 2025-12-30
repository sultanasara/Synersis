package sessionsprogram;

class Emp{
	double basesal;

	public Emp(double basesal) {
		super();
		this.basesal = basesal;
	}
	
	public void displayRole() {
		System.out.println("Employee");
	}

	public double getSal() {
		return basesal;
	}
	
	
}

class Mgr extends Emp{
	double bonus;

	public Mgr(double basesal, double bonus) {
		super(basesal);
		this.bonus = bonus;
	}

	public double getSal() {
		return bonus+basesal;
	}
	
	public void displayRole() {
		System.out.println("Manager");
	}
}

class Developer extends Emp{
	double incentive;

	public Developer(double basesal, double incentive) {
		super(basesal);
		this.incentive = incentive;
	}

	public double getSal() {
		return incentive+basesal;
	}
	
	public void displayRole() {
		System.out.println("Developer");
	}
}
public class TestPoly {

	public static void main(String[] args) {
		Emp e= new Mgr(30000, 5000);   //upcasting (Upcasting = assigning a child object to a parent reference)
		Emp e2=new Developer(30000, 3000);
		
		e.displayRole();
		System.out.println("Salary: "+ e.getSal());
		
		System.out.println("---------------------");
		
		e2.displayRole();
		System.out.println("Salary: "+ e2.getSal());
	}

}



//Method execution is decided by the OBJECT, not the reference BUT ONLY IF:

//Method is overridden
//Method exists in parent class
