package com.java.concepts;

public class StringDemo {

	public static void main(String[] args) {
		
		String s1 = new String("Hello");
		String s2 = "Mahesh";
		
		System.out.println(s1);
		System.out.println(s2);
		
		System.out.println(s1.length());
		
		System.out.println(s2.charAt(1));
		
		System.out.println(s1.concat(s2));
		
		System.out.println(s1.equals(s2));
		
		System.out.println(s1.equalsIgnoreCase(s2));

	}

}
