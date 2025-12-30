package sample;

import java.util.ArrayList;

class A {
    void show() {
        System.out.println("A");
    }
}

class B extends A {
    void show() {
        System.out.println("B");
    }
    void display() {
    	System.out.println("display");
    }
}

public class Test {
    public static void main(String[] args) {
        A obj = new B();
        obj.show();
       
    	
//    	ArrayList list = new ArrayList();
//    	list.add(10);
//    	list.add("Java");
//    	list.add(20.5);

//    	for (int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//		}
    	
//    	for (Object o : list) {
//    	    System.out.println(o);
//    	}
    }
}

