package session4;

public class MethodToDisplayLastDigit {
	
	public static int lastDigit(int a) {
		int rem=a%10;
		return rem;
	}

	public static void main(String[] args) {
		System.out.println(lastDigit(3450));
	}

}
