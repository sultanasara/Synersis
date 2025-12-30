package day2;

public class ForLoopPossibilities {

	public static void main(String[] args) {
		for (int i = 0; i <=4 ; i++) {
			System.out.println(i);
		}
		
		
		//irrespective of post/pre we will get same ot since after checking condn, it will jump to body
		//then updation 
		for (int i = 0; i <=4; ++i) {
			System.out.println(i);
		}
		
		System.out.println("-----------------");
		int x=1, y=8;
		for ( ; x!=y; ) {
			System.out.println(x);
			x++;
		}
		
		System.out.println("------------");
		int a=10,b=5;
		for (  ; a!=b;  ) {
			System.out.println(a);
			a--;
		}
	}

}
