package com.java.instancxe_variable_vs_static_variable;
//within same class
public class StaticVSStaticDemo {
	static int y=20;
	
	static void m1() {
		System.out.println("first method of InstanceVSStatic");
	}


	public static void main(String[] args) {//static method
		StaticVSStaticDemo i = new StaticVSStaticDemo();
		System.out.println(i.y);
		i.m1();
		

	}

}
