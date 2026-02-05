package com.java.instancxe_variable_vs_static_variable;
//within same class
public class StaticVSInstanceDemo {
	int y=20;//instance method
	
	void m1() {//instance method
		System.out.println("first method of InstanceVSStatic");
	}


	public static void main(String[] args) {//static method accessing instance members
		StaticVSInstanceDemo i = new StaticVSInstanceDemo();
		System.out.println(i.y);
		i.m1();
		

	}

}
