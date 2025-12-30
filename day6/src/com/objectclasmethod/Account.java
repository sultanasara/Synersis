package com.objectclasmethod;

import java.util.Objects;

public class Account {
	private long acno;
	private String ifsc;
	public Account(long acno, String ifsc) {
		super();
		this.acno = acno;
		this.ifsc = ifsc;
	}
	@Override
	public String toString() {
		return "Account [acno=" + acno + ", ifsc=" + ifsc + "]";
	}
	public long getAcno() {
		return acno;
	}
	public void setAcno(long acno) {
		this.acno = acno;
	}
	public String getIfsc() {
		return ifsc;
	}
	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
	@Override
	public int hashCode() {
		return Objects.hash(acno, ifsc);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Account other = (Account) obj;
		return acno == other.acno && Objects.equals(ifsc, other.ifsc);
	}
	
}

class SavingAccount extends Account{
	private double bal;
	
	public void displayAttributes() {
		System.out.println("Available Balance: "+bal);
	}
	public SavingAccount(long acno, String ifsc, double bal) {
		super(acno, ifsc);
		this.bal = bal;
	}

	@Override
	public String toString() {
		return "SavingAccount [bal=" + bal + "]";
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(bal);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		SavingAccount other = (SavingAccount) obj;
		return Double.doubleToLongBits(bal) == Double.doubleToLongBits(other.bal);
	}
}

class LoanAccount extends Account{
	private double loan_amnt;

	public LoanAccount(long acno, String ifsc, double loan_amnt) {
		super(acno, ifsc);
		this.loan_amnt = loan_amnt;
	}
	
	public void displayAttributes() {
		System.out.println("Loan Amount: "+loan_amnt);
	}

	@Override
	public String toString() {
		return "LoanAccount [loan_amnt=" + loan_amnt + "]";
	}

	public double getLoan_amnt() {
		return loan_amnt;
	}

	public void setLoan_amnt(double loan_amnt) {
		this.loan_amnt = loan_amnt;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(loan_amnt);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		LoanAccount other = (LoanAccount) obj;
		return Double.doubleToLongBits(loan_amnt) == Double.doubleToLongBits(other.loan_amnt);
	}
	
}
