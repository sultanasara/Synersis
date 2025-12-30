package earlyinstantiation;

public class CarDriver {

	public static void main(String[] args) {
		Engine e= new Engine(10101, "QweRty31213", "Petrol");
		Car c=new Car("Fortuner", "Black", e);  /// 1:  this early instantiation 
		System.out.println(c);
		Car c1=new Car("BMW", "Blue", new Engine(20102, "asdf98760", "Electric"));  ///2:
		System.out.println(c1);
	}

}
