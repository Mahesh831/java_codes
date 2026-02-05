package com.java.concepts;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Name");
		String name = sc.next();
		
		System.out.println("Enter your Rollno");
		int rollNo = sc.nextInt();//nextInt converts string into int
		
		System.out.println("Enter College Fee");
		double fee = sc.nextDouble();
		
		System.out.println("Name: "+name+", RollNumber: "+rollNo+", Total Fee: "+fee);
		
		sc.close();

	}

}
