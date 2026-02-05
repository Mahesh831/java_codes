package com.java.superkeyword;

class Parent1{
	void m1(){//instance variable
		System.out.println("Parent class");
	}
}
public class SuperMthod extends Parent1{
	void m1() {
		super.m1();
		System.out.println("Child class");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperMthod sp = new SuperMthod();
		sp.m1();

	}

}
