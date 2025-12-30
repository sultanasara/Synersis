package com.comparatortask;

import java.util.Arrays;

public class LaptopDriver {

	Laptop l[]= {new Laptop("HP", "Silver", 59999, 4.2),new Laptop("HP", "Black", 49999, 3.0),new Laptop("Dell", "Silver", 69999, 4.5),new Laptop("Lenovo", "Black", 79999, 4.4)};
	
	public void sortByBrand() {
		Arrays.sort(l, new CompareByBrand());
		for(Laptop l1: l)
			System.out.println(l1);
	}
	
	public void sortByRating() {
		Arrays.sort(l, new CompareByRating());
		for(Laptop l1: l)
			System.out.println(l1.rating+"---->"+l1.brand);
	}
	
	public void sortByPrice() {
		Arrays.sort(l, new CompareByPrice());
		for(Laptop l1: l)
			System.out.println(l1.brand+"--->"+l1.price);
	}
	
	public static void main(String[] args) {
		LaptopDriver d= new LaptopDriver();
		
		System.out.println("--------------- sort by brandname--------");
		d.sortByBrand();
		System.out.println();
		
		System.out.println("----- sort by rating--------");
		d.sortByRating();
		System.out.println();
		
		System.out.println("----- sort by price--------");
		d.sortByPrice();
	}

}
