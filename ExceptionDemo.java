package com.java.exception_handling;

public class ExceptionDemo {

	public static void main(String[] args) {
		try {
			int a=2;
			int b=0;
			int c=a/b;
			
			System.out.println(a);
			System.out.println(b);
			System.out.println(c);//here exception object is created
		}
		catch(ArithmeticException e){
			e.printStackTrace();//method to print details of the exception
		}
		finally {
			System.out.println("Finally will execute irrespective of exception");
		}
		
		System.out.println("always executed");

	}

}
