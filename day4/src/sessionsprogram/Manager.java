package sessionsprogram;

class Employee{
	int id;
	String name;
	
	public void displayEmp() {
		System.out.println("Emp_name: "+name+ "\nemp_id: "+id);
	}
}
//either we can use getter n setters to get the values and also constructors or directly now did 

public class Manager extends Employee{
	String dept;
	
	public void displayEmp() {
		super.displayEmp();
		System.out.println("Department: "+dept);
	}
	
	public static void main(String[] args) {
		Manager m=new Manager();
		m.id=101;
		m.name="sara";
		m.dept="IT";
		
		m.displayEmp();
		
	}
}

//Manager(int id, String name, String dept) {
//    super(id, name);      // assigning parent variables
//    this.dept = dept;     // assigning child variable
//}
