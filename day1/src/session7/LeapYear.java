package session7;

public class LeapYear {

	public static void main(String[] args) {
		int year=2100;
		
		if (year%4==0 && year%100!=0) {
			System.out.println("its leap year ");
		}
		else {
			System.out.println("not leap year ");
		}

	}

}
