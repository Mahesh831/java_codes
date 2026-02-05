package com.java.concepts;

import java.io.*;

public class BufferedReaderDemo {

	public static void main(String[] args) throws IOException {
		 
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter first number bro");
		int x = Integer.parseInt(br.readLine());
		
		System.out.println("Enter secound number bro");
		int y = Integer.parseInt(br.readLine());
		
		System.out.println("Total is "+(x+y));

	}

}
