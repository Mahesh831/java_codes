package com.java.concepts;

public class CommandLineArgsDemo {

	public static void main(String add[]) {
		
		int x = Integer.parseInt(add[0]);
		int y = Integer.parseInt(add[1]);
		int z = Integer.parseInt(add[2]);
		
		int a = x+y+z;
		
		System.out.println(a);

	}

}
