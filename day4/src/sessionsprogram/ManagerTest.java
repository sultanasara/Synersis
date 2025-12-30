package sessionsprogram;

class Employee1{
	
	private int eid;
	private String ename;
	private double sal;
	
	public Employee1(int eid, String ename, double sal) {
		this.eid = eid;
		this.ename = ename;
		this.sal = sal;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	public int getEid() {
		return eid;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", sal=" + sal + "]";
	}
	
	public void displayDetails() {
		System.out.println("Employee Details: \n" + "\nEid: " +eid+ "Ename: "+ename+"\nSalary: "+sal);
	}
}

class Dept extends Employee1{
	
	private Employee1 e;
	private String dept;
	private double bonus;
	
	public Dept(int sid, String ename, double sal,String dept, double bonus) {
		super(sid,ename,sal);
		this.dept = dept;
		this.bonus = bonus;
	}
	

//	public Dept(String dept, double bonus, Employee1 e) {
//		this.dept = dept;
//		this.bonus = bonus;
//		this.e = e;
//	}
//**** this is wrong since v r using extends that is (is a rel) and adding obj here and passing obj in const 
//	 gives (has -a rel) thats why error 


	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}

	public String getDept() {
		return dept;
	}
	
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Department: "+dept+ "\nBonus: "+bonus);
		System.out.println("====================");
	}
	
}
public class ManagerTest {
	
	public static void main(String[] args) {
		Dept d=new Dept(101, "Sara", 30000, "IT", 1500);
		d.displayDetails();

	}

}
