package com.objectclasmethod;

import java.util.Objects;

public class Employee {
	private int idno;
	private String ename;
	private double esal;
	
	public Employee(int idno, String ename, double esal) {
		super();
		this.idno = idno;
		this.ename = ename;
		this.esal = esal;
	}


	public void displayAttributes() {
		System.out.println("E_id: "+idno+"E_Name: "+ename+"Salary: "+esal);
	}
	
	
	public int getIdno() {
		return idno;
	}


	public void setIdno(int idno) {
		this.idno = idno;
	}


	public String getEname() {
		return ename;
	}


	public void setEname(String ename) {
		this.ename = ename;
	}


	public double getEsal() {
		return esal;
	}


	public void setEsal(double esal) {
		this.esal = esal;
	}


	@Override
	public int hashCode() {
		return Objects.hash(ename, esal, idno);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(ename, other.ename)
				&& Double.doubleToLongBits(esal) == Double.doubleToLongBits(other.esal) && idno == other.idno;
	}


	@Override
	public String toString() {
		return "Employee [idno=" + idno + ", ename=" + ename + ", esal=" + esal + "]";
	}


	public static void main(String[] args) {
		Employee e= new Employee(101, "John", 30000);
		Employee e1=new Employee(102, "sara", 30000);
		System.out.println(e);
		System.out.println(e.equals(e1));
		
	}

}
