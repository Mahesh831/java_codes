package com.java.exception_handling;

public class UserDefinedExcpDemo extends Exception {
	
	public UserDefinedExcpDemo(String str) {
		super(str);
	}

	public static void main(String[] args) throws UserDefinedExcpDemo {
		System.out.println("Enter your age");
		try {
			java.util.Scanner sc = new java.util.Scanner(System.in);
			int age = sc.nextInt();
			if(age<18) {
				throw new UserDefinedExcpDemo("not allowed for voting");
			}
			else {
				System.out.println("please vote");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("User Defined Exceptions Code");
	}
}
}
