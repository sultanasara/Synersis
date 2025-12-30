package com.hospital;

public abstract class User {
	 int age;
	 String email;
	 String date;
	public User(int age, String email, String date) {
		super();
		this.age = age;
		this.email = email;
		this.date = date;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return "User [age=" + age + ", email=" + email + ", date=" + date + "]";
	}
	
	public abstract void displayDetails();
}
