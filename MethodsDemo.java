package com.java.methods;

public class MethodsDemo {
	
	void add() {
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);	
	}

	public static void main(String[] args) {
		
		MethodsDemo md = new MethodsDemo();
		md.add();		
	}

}
