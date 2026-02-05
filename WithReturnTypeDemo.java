package com.java.methods;

public class WithReturnTypeDemo {
	
	int add() {
		int a=10;
		int b=20;
		int c=a+b;
		
		return c;
	}

	public static void main(String[] args) {
		WithReturnTypeDemo wr = new WithReturnTypeDemo();
		
		int result = wr.add();
		System.out.println(result);
	}

}
