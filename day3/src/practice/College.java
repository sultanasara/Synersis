package practice;

class Person{
	String name;
	int age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public void displayPerson() {
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
	}
}

// *************************************
class Student extends Person{
	int rollno;

	public Student(String name , int age, int rollno) {
		super(name,age);
		this.rollno = rollno;
	}
	
	public void displayStudent() {
		 //
		System.out.println("Name: "+name+"\nAge: "+age+"\nRollNo: "+rollno);
	}
}

//***************************************************

public class College extends Student{
	
	String degree;
	
	public College(String name, int age, int rollno, String degree) {
		super(name, age, rollno);
		this.degree=degree;
	}
	
	public void displayStudent() {
		System.out.println("Student of Our College: ");
		
//		super.displayPerson();   // calls Student's displayStudent()
		System.out.println(" Name: "+name+"\n Age: "+age+"\n RollNo: "+rollno+"\n Degree: "+degree);
	}
	
	public static void main(String[] args) {
		System.out.println("!!!!!!!!!!!!!!!!!!!");
		College c=new College("Mercy", 22, 1010, "B.Tech");
		c.displayStudent();
		
//		c.displayPerson();
	}

}
