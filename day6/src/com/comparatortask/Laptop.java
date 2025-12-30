package com.comparatortask;

import java.util.Objects;

final public class Laptop {
	String brand;
	String color;
	double price;
	double rating;
	
	public Laptop(String brand, String color, double price, double rating) {
		super();
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.rating = rating;
	}

	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", color=" + color + ", price=" + price + ", rating=" + rating + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(brand, color, price, rating);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Laptop other = (Laptop) obj;
		return Objects.equals(brand, other.brand) && Objects.equals(color, other.color)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price)
				&& Double.doubleToLongBits(rating) == Double.doubleToLongBits(other.rating);
	}
	
	
}
