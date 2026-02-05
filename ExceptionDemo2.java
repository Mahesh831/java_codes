package com.java.exception_handling;

//nested try blocks to print two exceptions

public class ExceptionDemo2 {

	public static void main(String[] args) {
		try {
			int a[] = {2,3};
			try {
				a[2]=3/0;
			}
			catch(ArithmeticException e) {
				e.printStackTrace();
			}
			a[3] = 7;
		}
		catch(ArrayIndexOutOfBoundsException aie){
			aie.printStackTrace();//method to print details of the exception
		}
		finally {
			System.out.println("Finally will execute irrespective of exception");
		}
		

	}

}
