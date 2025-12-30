package interfaces;

public interface Vehicle {
//	int a;  //since var r final v need to initialize also
	
	int a=123;
	
//	Vehicle(){
//		// Interfaces doesnt have constructors;
//	}
	
	void m1(); //it is absttract method 
	
//	static void m2(); // we cant give static abstract method
	
	static void m2() {
		System.out.println("This is static method....");  ///if v give static then body should be provided
	}
	
	void m3();
	
}
