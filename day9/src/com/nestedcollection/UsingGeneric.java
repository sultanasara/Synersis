package com.nestedcollection;

import java.util.ArrayList;
import java.util.List;

public class UsingGeneric<T> {
	List<T> l=new ArrayList<T>();
	
	public UsingGeneric(List<T> l) {
		super();
		this.l = l;
	}

	public void display() {
		System.out.println(this.l);
	}
	
	public static<T> void main(String[] args) {
		UsingGeneric<String> u= new UsingGeneric<String>(List.of("123","Qwerty","78.8"));
		UsingGeneric<Object> q=new UsingGeneric<Object>(List.of(321,"asdf",55,true));
		u.display();
		q.display();
	}

}
