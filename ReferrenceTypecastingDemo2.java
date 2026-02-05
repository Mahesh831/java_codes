package com.java.typecasting;

class Parent2{
	void show() {
		System.out.println("parent lo show method");
	}
	
	void display() {
		System.out.println("parent lo display method");
	}
}

class Child2 extends Parent2{
	void show() {
		System.out.println("child lo show method");
	}
	
	void print() {
		System.out.println("child lo print method");
	}
}

//DownCasting
public class ReferrenceTypecastingDemo2 {

	public static void main(String[] args) {
		Parent2 p = (Parent2) new Child2();//this is upcasting
		Child2 c = (Child2) p;//downcasting
		c.show();
		c.display();
		c.print();

	}

}
