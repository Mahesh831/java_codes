package com.java.methodoverloading;

public class MethodOverloadingDemo {
	
	void add() {//instance method
		System.out.println();
	}
	
	void add(int x, int y) {
		System.out.println("No of parameters "+(x+y));
	}
	
	void add(int x, double y) {
		System.out.println("Type of parameters "+(x+y));
	}
	void add(double x, int y) {
		System.out.println("Order of parameters "+(x+y));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloadingDemo mo = new MethodOverloadingDemo();
		
		mo.add(2,3);
		mo.add(2,3.7);
		mo.add(2.4,3);
		

	}

}
