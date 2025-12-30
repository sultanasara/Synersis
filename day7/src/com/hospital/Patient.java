package com.hospital;

public class Patient extends User{
	private String name;
	
	public Patient(int age, String email, String date, String name) {
		super(age, email, date);
		this.name=name;
		
	}

	@Override
	public String toString() {
		return "Patient [name=" + name + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public void displayDetails() {
		System.out.println("P-name: "+name+"email: "+email+"Age: "+age);
	}

	

}
