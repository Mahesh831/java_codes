package com.java.exception_handling;

import java.util.Scanner;

public class NewUDE extends Exception{
	
	NewUDE(String n){
		super(n);
	}
	
	public static void main(String[] args) throws NewUDE{
		
		
		try {
			Scanner sc = new Scanner(System.in);
			
			int age=sc.nextInt();
			if(age<18) {
				throw new NewUDE("exception");
			}
			else {
				System.out.println("eligible");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("executes irrespective to exception");
		}
	}

}
