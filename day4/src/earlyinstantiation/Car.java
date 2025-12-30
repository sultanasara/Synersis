package earlyinstantiation;

public class Car {
	private String brand;
	private String color;
	Engine e;
	
	
	public Car(String brand, String color, Engine e) {
		super();
		this.brand = brand;
		this.color = color;
		this.e = e;
	}


	public String getBrand() {
		return brand;
	}


	public void setBrand(String brand) {
		this.brand = brand;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public Engine getE() {
		return e;
	}


	public void setE(Engine e) {
		this.e = e;
	}


	@Override
	public String toString() {
		return "Car [brand=" + brand + ", color=" + color + ", e=" + e + "]";
	}
	
	
}
