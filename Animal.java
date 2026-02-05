package com.java.Abstarctthings;

abstract class Dog { //abstract class
	
	abstract void sound();//abstract method
	
	void display() {
		System.out.println("concrete method");
	}
	
	Dog(){
		System.out.println("Cons");
	}
}

class Animal extends Dog {
	
	void sound() {
		System.out.println("bark");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d = new Animal();
		d.sound();
		}

}