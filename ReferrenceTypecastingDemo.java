package com.java.typecasting;

class Parent{
	void show() {
		System.out.println("parent lo show method");
	}
	
	void display() {
		System.out.println("parent lo display method");
	}
}

class Child extends Parent{
	void show() {
		System.out.println("child lo show method");
	}
	
	void print() {
		System.out.println("child lo display method");
	}
}

//Upcasting
public class ReferrenceTypecastingDemo {

	public static void main(String[] args) {
		Parent p = (Parent) new Child();//this is upcasting
		p.show();
		p.display();
		//p.print(); cant access this because only the overriden  methods in child cls can be accessed in upcasting

	}

}
