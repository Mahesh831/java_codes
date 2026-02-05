package com.java.methodoverloading;

class Parent{
	void display() {
		System.out.println("Parent Class ni");
	}
}

public class SameClassAndChildClass extends Parent {
	
	void display(int x) {
		System.out.println("Nenu Child Class ni");
	}
	
	public static void main(String[] args) {
		
		SameClassAndChildClass sc = new SameClassAndChildClass();
		sc.display();//calls parent class
		sc.display(6);//calls child class
	}

}
