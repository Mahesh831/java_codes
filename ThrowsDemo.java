package com.java.exception_handling;

public class ThrowsDemo {
	static void validate() throws ArithmeticException { //throws only indicates the exceptions that may occur in compile time
		
		int a=3/0;
		System.out.println(a);
	}

	public static void main(String[] args) {
		try {
			
		validate();
		}
		catch(ArithmeticException e) {
			e.printStackTrace();
		}
		System.out.println("throws Completed");

	}

}
