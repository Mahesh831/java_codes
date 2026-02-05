package com.java.inheritance;

class Animal{//parent class
	void eat() {
	System.out.println("Eating");
	}
}

class Dog extends Animal{//child extends parent
	void bark() {
	System.out.println("Barking");
	}
}

class Cat extends Animal{//child extends parent
	void meow() {
	System.out.println("Meow");
	}
}

public class Hierarchical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d = new Dog();//have to create object of child class for accessing
		d.bark();
		d.eat();
		Cat c = new Cat();//have to create object of child class for accessing
		c.meow();
		c.eat();

	}

}
