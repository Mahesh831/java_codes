package com.java.typecasting;

//narrowing large to small
public class PrimitiveDemo2 {
	
	public static void main(String[] args) {
		int x = 66;
		char c = (char)x;//A=65, B=66.....
		
		System.out.println(x);
		System.out.println(c);
	}
}
