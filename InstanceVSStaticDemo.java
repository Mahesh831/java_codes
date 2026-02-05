package com.java.instancxe_variable_vs_static_variable;
//within same class
public class InstanceVSStaticDemo {
	static int y=10;
	
	static void m1() {
		System.out.println("first method of InstanceVSStatic");
	}
	
	void m2() {
		System.out.println(y);
		m1(); 
	}

	public static void main(String[] args) {
		InstanceVSStaticDemo i = new InstanceVSStaticDemo();
		i.m2();

	}

}
