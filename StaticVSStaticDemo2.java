package com.java.instancxe_variable_vs_static_variable;
//within same class
public class StaticVSStaticDemo2 {


	public static void main(String[] args) {
		StaticVSStaticDemo i = new StaticVSStaticDemo();
		System.out.println(StaticVSStaticDemo.y);//or
		System.out.println(i.y);
		i.m1();
		

	}

}
