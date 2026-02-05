package com.java.exception_handling;

public class ThrowDemo {
	static void validateAge(int age) {
		if(age<18) {
			throw new ArithmeticException("You r not eligible for voting");
		}
		else {
			System.out.println("You are Eligible for Voting");
		}
	}

	public static void main(String[] args) {
		validateAge(18);
		System.out.println("Voting Completed");

	}

}
