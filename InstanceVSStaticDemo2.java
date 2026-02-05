package com.java.instancxe_variable_vs_static_variable;
//within same class
public class InstanceVSStaticDemo2 {

	
	void m2() {
		InstanceVSStaticDemo i = new InstanceVSStaticDemo();
		System.out.println(InstanceVSStaticDemo.y);//can be access via class name or object
		System.out.println(i.y);//via object
		i.m1(); 
	}

	public static void main(String[] args) {
		InstanceVSStaticDemo2 i = new InstanceVSStaticDemo2();
		i.m2();

	}

}
