package exception;

public class InteruptedException {

	public static void main(String[] args) throws InterruptedException {
		for (int i = 1; i <= 5; i++) {
			System.out.println(i);
			Thread.sleep(3000);
//			Unresolved compilation problem: 
//			Unhandled exception type InterruptedException   (if v dont do throws declaration)

		}
	}

}
