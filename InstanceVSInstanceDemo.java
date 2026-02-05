package com.java.instancxe_variable_vs_static_variable;
//within same class
public class InstanceVSInstanceDemo {
	int y=10;
	
	void m1() {
		System.out.println("first method");
	}
	
	void m2() {
		System.out.println(y);
		m1(); 
	}

	public static void main(String[] args) {
		InstanceVSInstanceDemo i = new InstanceVSInstanceDemo();
		i.m2();

	}

}
