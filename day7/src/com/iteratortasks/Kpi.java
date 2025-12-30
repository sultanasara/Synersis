package com.iteratortasks;

import java.util.Objects;

public class Kpi<T> {
	public T revenue;
	public T profit;
	public T sales;
		
	public Kpi(T revenue, T profit, T sales) {
		super();
		this.revenue = revenue;
		this.profit = profit;
		this.sales = sales;
	}

	@Override
	public int hashCode() {
		return Objects.hash(profit, revenue, sales);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Kpi other = (Kpi) obj;
		return Objects.equals(profit, other.profit) && Objects.equals(revenue, other.revenue)
				&& Objects.equals(sales, other.sales);
	}

	@Override
	public String toString() {
		return "Kpi [revenue=" + revenue + ", profit=" + profit + ", sales=" + sales + "]";
	}

	public static void main(String[] args) {
		Kpi k= new Kpi (123, 12.3f, 54306);
		System.out.println(k);
	}

}
