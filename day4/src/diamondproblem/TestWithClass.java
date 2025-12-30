package diamondproblem;

public class TestWithClass implements Doctor, Physician {

	public static void main(String[] args) {
		
		TestWithClass t=new TestWithClass();
		t.treatment();  
		t.specialization();
		
		System.out.println(t.hours+"==>"+t.eligibility);
//		t.salary();  cant be accessed since its static methods r not inherited from interface
		
		System.out.println("Can be accessed with interface name directly...");
		
		Doctor.salary(); //can be accessed with className/interface Name
		System.out.println(Doctor.hours);
//		Doctor.treatment();  Cannot make a static reference to the non-static method treatment() from the type Doctor since its abstract method
		
		System.out.println(Physician.eligibility); // this can also be accessed
	}

	@Override
	public void treatment() {
		System.out.println("Will provide best treaatment");
		System.out.println("Working hours are: "+hours);
	}

	@Override
	public void specialization() {
		System.out.println(eligibility +"^^^^^^ is direclty accessed with in its respective abstract method ^^^^^");
	}	

}
